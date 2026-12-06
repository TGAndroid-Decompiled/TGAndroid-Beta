package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
public abstract class gc6 implements yra {
    public static final Method Q;
    public static final Method R;
    public static final Method S;
    public x63 E;
    public View F;
    public AdapterView.OnItemClickListener G;
    public final Handler L;
    public Rect N;
    public boolean O;
    public final fq P;
    public final Context a;
    public ListAdapter b;
    public cu3 c;
    public int f;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public final int d = -2;
    public int e = -2;
    public final short n = 1002;
    public int x = 0;
    public final int y = Integer.MAX_VALUE;
    public final ec6 H = new ec6(this, (byte) 1);
    public final s34 I = new s34(this, (byte) 3);
    public final fc6 J = new fc6(this);
    public final ec6 K = new ec6(this, (byte) 0);
    public final Rect M = new Rect();

    static {
        int i = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i <= 28) {
            try {
                Q = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                S = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                R = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public gc6(Context context, AttributeSet attributeSet, int i) {
        Drawable drawable;
        int resourceId;
        this.a = context;
        this.L = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y89.o, i, 0);
        this.f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.r = true;
        }
        obtainStyledAttributes.recycle();
        ?? popupWindow = new PopupWindow(context, attributeSet, i, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, y89.s, i, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            popupWindow.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        if (obtainStyledAttributes2.hasValue(0) && (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) != 0) {
            drawable = pzd.a(context, resourceId);
        } else {
            drawable = obtainStyledAttributes2.getDrawable(0);
        }
        popupWindow.setBackgroundDrawable(drawable);
        obtainStyledAttributes2.recycle();
        this.P = popupWindow;
        popupWindow.setInputMethodMode(1);
    }

    @Override
    public final boolean a() {
        return this.P.isShowing();
    }

    public final int b() {
        return this.f;
    }

    public final void c(int i) {
        this.f = i;
    }

    @Override
    public final cu3 d() {
        return this.c;
    }

    @Override
    public final void dismiss() {
        fq fqVar = this.P;
        fqVar.dismiss();
        fqVar.setContentView(null);
        this.c = null;
        this.L.removeCallbacks(this.H);
    }

    @Override
    public final void g() {
        int i;
        boolean z;
        int a;
        int makeMeasureSpec;
        int i2;
        int i3;
        boolean z2;
        cu3 cu3Var;
        int i4;
        int i5;
        cu3 cu3Var2 = this.c;
        Context context = this.a;
        fq fqVar = this.P;
        int i6 = 0;
        if (cu3Var2 == null) {
            cu3 q = q(context, !this.O);
            this.c = q;
            q.setAdapter(this.b);
            this.c.setOnItemClickListener(this.G);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new bc6(this, (byte) 0));
            this.c.setOnScrollListener(this.J);
            fqVar.setContentView(this.c);
        } else {
            ViewGroup viewGroup = (ViewGroup) fqVar.getContentView();
        }
        Drawable background = fqVar.getBackground();
        Rect rect = this.M;
        if (background != null) {
            background.getPadding(rect);
            int i7 = rect.top;
            i = rect.bottom + i7;
            if (!this.r) {
                this.h = -i7;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        if (fqVar.getInputMethodMode() == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.F;
        int i8 = this.h;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = R;
            if (method != null) {
                try {
                    a = ((Integer) method.invoke(fqVar, view, Integer.valueOf(i8), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            a = fqVar.getMaxAvailableHeight(view, i8);
        } else {
            a = cc6.a(fqVar, view, i8, z);
        }
        int i9 = this.d;
        if (i9 == -1) {
            i3 = a + i;
        } else {
            int i10 = this.e;
            if (i10 != -2) {
                if (i10 != -1) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                } else {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
                }
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int a2 = this.c.a(makeMeasureSpec, a);
            if (a2 > 0) {
                i2 = this.c.getPaddingBottom() + this.c.getPaddingTop() + i;
            } else {
                i2 = 0;
            }
            i3 = a2 + i2;
        }
        if (fqVar.getInputMethodMode() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        fqVar.setWindowLayoutType(this.n);
        if (fqVar.isShowing()) {
            View view2 = this.F;
            WeakHashMap weakHashMap = gpc.a;
            if (view2.isAttachedToWindow()) {
                int i11 = this.e;
                if (i11 == -1) {
                    i11 = -1;
                } else if (i11 == -2) {
                    i11 = this.F.getWidth();
                }
                if (i9 == -1) {
                    if (z2) {
                        i9 = i3;
                    } else {
                        i9 = -1;
                    }
                    int i12 = this.e;
                    if (z2) {
                        if (i12 == -1) {
                            i5 = -1;
                        } else {
                            i5 = 0;
                        }
                        fqVar.setWidth(i5);
                        fqVar.setHeight(0);
                    } else {
                        if (i12 == -1) {
                            i6 = -1;
                        }
                        fqVar.setWidth(i6);
                        fqVar.setHeight(-1);
                    }
                } else if (i9 == -2) {
                    i9 = i3;
                }
                fqVar.setOutsideTouchable(true);
                View view3 = this.F;
                int i13 = i11;
                int i14 = this.f;
                int i15 = this.h;
                if (i13 < 0) {
                    i4 = -1;
                } else {
                    i4 = i13;
                }
                if (i9 < 0) {
                    i9 = -1;
                }
                fqVar.update(view3, i14, i15, i4, i9);
                return;
            }
            return;
        }
        int i16 = this.e;
        if (i16 == -1) {
            i16 = -1;
        } else if (i16 == -2) {
            i16 = this.F.getWidth();
        }
        if (i9 == -1) {
            i9 = -1;
        } else if (i9 == -2) {
            i9 = i3;
        }
        fqVar.setWidth(i16);
        fqVar.setHeight(i9);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = Q;
            if (method2 != null) {
                try {
                    method2.invoke(fqVar, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            dc6.b(fqVar, true);
        }
        fqVar.setOutsideTouchable(true);
        fqVar.setTouchInterceptor(this.I);
        if (this.w) {
            fqVar.setOverlapAnchor(this.s);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = S;
            if (method3 != null) {
                try {
                    method3.invoke(fqVar, this.N);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            dc6.a(fqVar, this.N);
        }
        fqVar.showAsDropDown(this.F, this.f, this.h, this.x);
        this.c.setSelection(-1);
        if ((!this.O || this.c.isInTouchMode()) && (cu3Var = this.c) != null) {
            cu3Var.setListSelectionHidden(true);
            cu3Var.requestLayout();
        }
        if (!this.O) {
            this.L.post(this.K);
        }
    }

    public final Drawable h() {
        return this.P.getBackground();
    }

    public final void j(Drawable drawable) {
        this.P.setBackgroundDrawable(drawable);
    }

    public final void k(int i) {
        this.h = i;
        this.r = true;
    }

    public final int o() {
        if (!this.r) {
            return 0;
        }
        return this.h;
    }

    public void p(ListAdapter listAdapter) {
        x63 x63Var = this.E;
        if (x63Var == null) {
            this.E = new x63(this, (byte) 1);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(x63Var);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.E);
        }
        cu3 cu3Var = this.c;
        if (cu3Var != null) {
            cu3Var.setAdapter(this.b);
        }
    }

    public cu3 q(Context context, boolean z) {
        return new cu3(context, z);
    }

    public final void r(int i) {
        Drawable background = this.P.getBackground();
        if (background != null) {
            Rect rect = this.M;
            background.getPadding(rect);
            this.e = rect.left + rect.right + i;
            return;
        }
        this.e = i;
    }
}
