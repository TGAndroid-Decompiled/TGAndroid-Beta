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
public abstract class qpc {
    public static WeakHashMap a = null;
    public static Field b = null;
    public static boolean c = false;
    public static final int[] d = {2131296272, 2131296273, 2131296284, 2131296295, 2131296298, 2131296299, 2131296300, 2131296301, 2131296302, 2131296303, 2131296274, 2131296275, 2131296276, 2131296277, 2131296278, 2131296279, 2131296280, 2131296281, 2131296282, 2131296283, 2131296285, 2131296286, 2131296287, 2131296288, 2131296289, 2131296290, 2131296291, 2131296292, 2131296293, 2131296294, 2131296296, 2131296297};
    public static final dpc e = new Object();
    public static final fpc f = new fpc();

    public static grc a(View view) {
        WeakHashMap weakHashMap = a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            a = weakHashMap;
        }
        grc grcVar = (grc) weakHashMap.get(view);
        if (grcVar == null) {
            grc grcVar2 = new grc(view);
            a.put(view, grcVar2);
            return grcVar2;
        }
        return grcVar;
    }

    public static kbd b(View view, kbd kbdVar) {
        WindowInsets a2;
        WindowInsets g = kbdVar.g();
        if (g != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                a2 = npc.a(view, g);
            } else {
                a2 = gpc.a(view, g);
            }
            if (!a2.equals(g)) {
                return kbd.h(view, a2);
            }
        }
        return kbdVar;
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = ppc.d;
            ppc ppcVar = (ppc) view.getTag(2131296696);
            ppc ppcVar2 = ppcVar;
            if (ppcVar == null) {
                ?? obj = new Object();
                obj.a = null;
                obj.b = null;
                obj.c = null;
                view.setTag(2131296696, obj);
                ppcVar2 = obj;
            }
            if (keyEvent.getAction() == 0) {
                WeakHashMap weakHashMap = ppcVar2.a;
                if (weakHashMap != null) {
                    weakHashMap.clear();
                }
                ArrayList arrayList2 = ppc.d;
                if (!arrayList2.isEmpty()) {
                    synchronized (arrayList2) {
                        if (ppcVar2.a == null) {
                            ppcVar2.a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = ppc.d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                ppcVar2.a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    ppcVar2.a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    }
                }
            }
            View a2 = ppcVar2.a(view);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (a2 != null && !KeyEvent.isModifierKey(keyCode)) {
                    SparseArray sparseArray = ppcVar2.b;
                    if (sparseArray == null) {
                        sparseArray = new SparseArray();
                        ppcVar2.b = sparseArray;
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
            ArrayList arrayList2 = ppc.d;
            ppc ppcVar = (ppc) view.getTag(2131296696);
            WeakReference weakReference = null;
            ppc ppcVar2 = ppcVar;
            if (ppcVar == null) {
                ?? obj = new Object();
                obj.a = null;
                obj.b = null;
                obj.c = null;
                view.setTag(2131296696, obj);
                ppcVar2 = obj;
            }
            WeakReference weakReference2 = ppcVar2.c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                ppcVar2.c = new WeakReference(keyEvent);
                SparseArray sparseArray = ppcVar2.b;
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    ppcVar2.b = sparseArray;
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
                    odc.d();
                    return false;
                }
            }
        }
        return false;
    }

    public static View.AccessibilityDelegate e(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mpc.a(view);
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

    public static ArrayList f(hs7 hs7Var) {
        ArrayList arrayList = (ArrayList) hs7Var.getTag(2131296684);
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            hs7Var.setTag(2131296684, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public static String[] g(gq gqVar) {
        if (Build.VERSION.SDK_INT >= 31) {
            return opc.a(gqVar);
        }
        return (String[]) gqVar.getTag(2131296691);
    }

    public static void h(int i, View view) {
        Object tag;
        boolean z;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            int i2 = Build.VERSION.SDK_INT;
            CharSequence charSequence = null;
            if (i2 >= 28) {
                tag = lpc.a(view);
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
                        charSequence = lpc.a(view);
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
                    charSequence = lpc.a(view);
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

    public static kbd i(View view, kbd kbdVar) {
        WindowInsets g = kbdVar.g();
        if (g != null) {
            WindowInsets b2 = gpc.b(view, g);
            if (!b2.equals(g)) {
                return kbd.h(view, b2);
            }
        }
        return kbdVar;
    }

    public static fy2 j(View view, fy2 fy2Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + fy2Var + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return opc.b(view, fy2Var);
        }
        fvb fvbVar = (fvb) view.getTag(2131296690);
        lz7 lz7Var = e;
        if (fvbVar != null) {
            fy2 a2 = fvb.a(view, fy2Var);
            if (a2 == null) {
                return null;
            }
            if (view instanceof lz7) {
                lz7Var = (lz7) view;
            }
            return lz7Var.a(a2);
        }
        if (view instanceof lz7) {
            lz7Var = (lz7) view;
        }
        return lz7Var.a(fy2Var);
    }

    public static void k(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            mpc.b(view, context, iArr, attributeSet, typedArray, i, 0);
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
        new epc(2131296687, CharSequence.class, 8, 28, (byte) 1).a(view, charSequence);
        fpc fpcVar = f;
        if (charSequence != null) {
            WeakHashMap weakHashMap = fpcVar.a;
            if (view.isShown() && view.getWindowVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            weakHashMap.put(view, Boolean.valueOf(z));
            view.addOnAttachStateChangeListener(fpcVar);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(fpcVar);
                return;
            }
            return;
        }
        fpcVar.a.remove(view);
        view.removeOnAttachStateChangeListener(fpcVar);
        view.getViewTreeObserver().removeOnGlobalLayoutListener(fpcVar);
    }
}
