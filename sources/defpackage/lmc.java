package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
public abstract class lmc {
    public static WeakHashMap a = null;
    public static Field b = null;
    public static boolean c = false;
    public static final int[] d = {2131296272, 2131296273, 2131296284, 2131296295, 2131296298, 2131296299, 2131296300, 2131296301, 2131296302, 2131296303, 2131296274, 2131296275, 2131296276, 2131296277, 2131296278, 2131296279, 2131296280, 2131296281, 2131296282, 2131296283, 2131296285, 2131296286, 2131296287, 2131296288, 2131296289, 2131296290, 2131296291, 2131296292, 2131296293, 2131296294, 2131296296, 2131296297};
    public static final ylc e = new Object();
    public static final amc f = new amc();

    public static coc a(View view) {
        WeakHashMap weakHashMap = a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            a = weakHashMap;
        }
        coc cocVar = (coc) weakHashMap.get(view);
        if (cocVar == null) {
            coc cocVar2 = new coc(view);
            a.put(view, cocVar2);
            return cocVar2;
        }
        return cocVar;
    }

    public static e8d b(View view, e8d e8dVar) {
        WindowInsets a2;
        WindowInsets g = e8dVar.g();
        if (g != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                a2 = imc.a(view, g);
            } else {
                a2 = bmc.a(view, g);
            }
            if (!a2.equals(g)) {
                return e8d.h(view, a2);
            }
        }
        return e8dVar;
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = kmc.d;
            kmc kmcVar = (kmc) view.getTag(2131296696);
            kmc kmcVar2 = kmcVar;
            if (kmcVar == null) {
                ?? obj = new Object();
                obj.a = null;
                obj.b = null;
                obj.c = null;
                view.setTag(2131296696, obj);
                kmcVar2 = obj;
            }
            if (keyEvent.getAction() == 0) {
                WeakHashMap weakHashMap = kmcVar2.a;
                if (weakHashMap != null) {
                    weakHashMap.clear();
                }
                ArrayList arrayList2 = kmc.d;
                if (!arrayList2.isEmpty()) {
                    synchronized (arrayList2) {
                        if (kmcVar2.a == null) {
                            kmcVar2.a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = kmc.d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                kmcVar2.a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    kmcVar2.a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    }
                }
            }
            View a2 = kmcVar2.a(view);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (a2 != null && !KeyEvent.isModifierKey(keyCode)) {
                    SparseArray sparseArray = kmcVar2.b;
                    if (sparseArray == null) {
                        sparseArray = new SparseArray();
                        kmcVar2.b = sparseArray;
                    }
                    sparseArray.put(keyCode, new WeakReference(a2));
                }
            }
            if (a2 != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean d(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = kmc.d;
            kmc kmcVar = (kmc) view.getTag(2131296696);
            WeakReference weakReference = null;
            kmc kmcVar2 = kmcVar;
            if (kmcVar == null) {
                ?? obj = new Object();
                obj.a = null;
                obj.b = null;
                obj.c = null;
                view.setTag(2131296696, obj);
                kmcVar2 = obj;
            }
            WeakReference weakReference2 = kmcVar2.c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                kmcVar2.c = new WeakReference(keyEvent);
                SparseArray sparseArray = kmcVar2.b;
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    kmcVar2.b = sparseArray;
                }
                if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
                    sparseArray.removeAt(indexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(2131296697)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    kic.d();
                    return false;
                }
            }
        }
        return false;
    }

    public static View.AccessibilityDelegate e(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return hmc.a(view);
        }
        if (!c) {
            if (b == null) {
                try {
                    Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                    b = declaredField;
                    declaredField.setAccessible(true);
                } catch (Throwable unused) {
                    c = true;
                    return null;
                }
            }
            try {
                Object obj = b.get(view);
                if (obj instanceof View.AccessibilityDelegate) {
                    return (View.AccessibilityDelegate) obj;
                }
                return null;
            } catch (Throwable unused2) {
                c = true;
                return null;
            }
        }
        return null;
    }

    public static ArrayList f(cq7 cq7Var) {
        ArrayList arrayList = (ArrayList) cq7Var.getTag(2131296684);
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            cq7Var.setTag(2131296684, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public static String[] g(gp gpVar) {
        if (Build.VERSION.SDK_INT >= 31) {
            return jmc.a(gpVar);
        }
        return (String[]) gpVar.getTag(2131296691);
    }

    public static void h(int i, View view) {
        Object tag;
        boolean z;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            int i2 = Build.VERSION.SDK_INT;
            CharSequence charSequence = null;
            if (i2 >= 28) {
                tag = gmc.a(view);
            } else {
                tag = view.getTag(2131296687);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            if (((CharSequence) tag) != null && view.isShown() && view.getWindowVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            int i3 = 32;
            if (view.getAccessibilityLiveRegion() == 0 && !z) {
                if (i == 32) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    view.onInitializeAccessibilityEvent(obtain);
                    obtain.setEventType(32);
                    obtain.setContentChangeTypes(i);
                    obtain.setSource(view);
                    view.onPopulateAccessibilityEvent(obtain);
                    List<CharSequence> text = obtain.getText();
                    if (i2 >= 28) {
                        charSequence = gmc.a(view);
                    } else {
                        Object tag2 = view.getTag(2131296687);
                        if (CharSequence.class.isInstance(tag2)) {
                            charSequence = tag2;
                        }
                    }
                    text.add(charSequence);
                    accessibilityManager.sendAccessibilityEvent(obtain);
                    return;
                } else if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                } else {
                    return;
                }
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            if (!z) {
                i3 = 2048;
            }
            obtain2.setEventType(i3);
            obtain2.setContentChangeTypes(i);
            if (z) {
                List<CharSequence> text2 = obtain2.getText();
                if (i2 >= 28) {
                    charSequence = gmc.a(view);
                } else {
                    Object tag3 = view.getTag(2131296687);
                    if (CharSequence.class.isInstance(tag3)) {
                        charSequence = tag3;
                    }
                }
                text2.add(charSequence);
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
            }
            view.sendAccessibilityEventUnchecked(obtain2);
        }
    }

    public static e8d i(View view, e8d e8dVar) {
        WindowInsets g = e8dVar.g();
        if (g != null) {
            WindowInsets b2 = bmc.b(view, g);
            if (!b2.equals(g)) {
                return e8d.h(view, b2);
            }
        }
        return e8dVar;
    }

    public static fx2 j(View view, fx2 fx2Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + fx2Var + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return jmc.b(view, fx2Var);
        }
        yrb yrbVar = (yrb) view.getTag(2131296690);
        mw7 mw7Var = e;
        if (yrbVar != null) {
            fx2 a2 = yrb.a(view, fx2Var);
            if (a2 == null) {
                return null;
            }
            if (view instanceof mw7) {
                mw7Var = (mw7) view;
            }
            return mw7Var.a(a2);
        }
        if (view instanceof mw7) {
            mw7Var = (mw7) view;
        }
        return mw7Var.a(fx2Var);
    }

    public static void k(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            hmc.b(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    public static void l(View view, r4 r4Var) {
        q4 q4Var;
        if (r4Var == null && (e(view) instanceof q4)) {
            r4Var = new r4();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        if (r4Var == null) {
            q4Var = null;
        } else {
            q4Var = r4Var.b;
        }
        view.setAccessibilityDelegate(q4Var);
    }

    public static void m(View view, CharSequence charSequence) {
        boolean z;
        new zlc(2131296687, CharSequence.class, 8, 28, (byte) 1).a(view, charSequence);
        amc amcVar = f;
        if (charSequence != null) {
            WeakHashMap weakHashMap = amcVar.a;
            if (view.isShown() && view.getWindowVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            weakHashMap.put(view, Boolean.valueOf(z));
            view.addOnAttachStateChangeListener(amcVar);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(amcVar);
                return;
            }
            return;
        }
        amcVar.a.remove(view);
        view.removeOnAttachStateChangeListener(amcVar);
        view.getViewTreeObserver().removeOnGlobalLayoutListener(amcVar);
    }
}
