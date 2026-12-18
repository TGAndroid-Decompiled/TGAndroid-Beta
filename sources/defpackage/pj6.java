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
public abstract class pj6 implements u1b {
    public static final Method T;
    public static final Method U;
    public static final Method V;
    public s83 H;
    public View I;
    public AdapterView.OnItemClickListener J;
    public final Handler O;
    public Rect Q;
    public boolean R;
    public final oq S;
    public final Context a;
    public ListAdapter b;
    public jx3 c;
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
    public final nj6 K = new nj6(this, (byte) 1);
    public final e74 L = new e74(this, (byte) 3);
    public final oj6 M = new oj6(this);
    public final nj6 N = new nj6(this, (byte) 0);
    public final Rect P = new Rect();

    static {
        int i = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i <= 28) {
            try {
                T = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                V = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                U = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public pj6(Context context, AttributeSet attributeSet, int i) {
        Drawable drawable;
        int resourceId;
        this.a = context;
        this.O = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wh9.o, i, 0);
        this.f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.r = true;
        }
        obtainStyledAttributes.recycle();
        ?? popupWindow = new PopupWindow(context, attributeSet, i, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, wh9.s, i, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            popupWindow.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        if (obtainStyledAttributes2.hasValue(0) && (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) != 0) {
            drawable = tce.a(context, resourceId);
        } else {
            drawable = obtainStyledAttributes2.getDrawable(0);
        }
        popupWindow.setBackgroundDrawable(drawable);
        obtainStyledAttributes2.recycle();
        this.S = popupWindow;
        popupWindow.setInputMethodMode(1);
    }

    @Override
    public final boolean a() {
        return this.S.isShowing();
    }

    public final int b() {
        return this.f;
    }

    public final void c(int i) {
        this.f = i;
    }

    @Override
    public final jx3 d() {
        return this.c;
    }

    @Override
    public final void dismiss() {
        oq oqVar = this.S;
        oqVar.dismiss();
        oqVar.setContentView(null);
        this.c = null;
        this.O.removeCallbacks(this.K);
    }

    public final Drawable f() {
        return this.S.getBackground();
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
        jx3 jx3Var;
        int i4;
        int i5;
        jx3 jx3Var2 = this.c;
        Context context = this.a;
        oq oqVar = this.S;
        int i6 = 0;
        if (jx3Var2 == null) {
            jx3 p = p(context, !this.R);
            this.c = p;
            p.setAdapter(this.b);
            this.c.setOnItemClickListener(this.J);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new kj6(this, (byte) 0));
            this.c.setOnScrollListener(this.M);
            oqVar.setContentView(this.c);
        } else {
            ViewGroup viewGroup = (ViewGroup) oqVar.getContentView();
        }
        Drawable background = oqVar.getBackground();
        Rect rect = this.P;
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
        if (oqVar.getInputMethodMode() == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.I;
        int i8 = this.h;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = U;
            if (method != null) {
                try {
                    a = ((Integer) method.invoke(oqVar, view, Integer.valueOf(i8), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            a = oqVar.getMaxAvailableHeight(view, i8);
        } else {
            a = lj6.a(oqVar, view, i8, z);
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
        if (oqVar.getInputMethodMode() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        oqVar.setWindowLayoutType(this.n);
        if (oqVar.isShowing()) {
            View view2 = this.I;
            WeakHashMap weakHashMap = c2d.a;
            if (view2.isAttachedToWindow()) {
                int i11 = this.e;
                if (i11 == -1) {
                    i11 = -1;
                } else if (i11 == -2) {
                    i11 = this.I.getWidth();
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
                        oqVar.setWidth(i5);
                        oqVar.setHeight(0);
                    } else {
                        if (i12 == -1) {
                            i6 = -1;
                        }
                        oqVar.setWidth(i6);
                        oqVar.setHeight(-1);
                    }
                } else if (i9 == -2) {
                    i9 = i3;
                }
                oqVar.setOutsideTouchable(true);
                View view3 = this.I;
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
                oqVar.update(view3, i14, i15, i4, i9);
                return;
            }
            return;
        }
        int i16 = this.e;
        if (i16 == -1) {
            i16 = -1;
        } else if (i16 == -2) {
            i16 = this.I.getWidth();
        }
        if (i9 == -1) {
            i9 = -1;
        } else if (i9 == -2) {
            i9 = i3;
        }
        oqVar.setWidth(i16);
        oqVar.setHeight(i9);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = T;
            if (method2 != null) {
                try {
                    method2.invoke(oqVar, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            mj6.b(oqVar, true);
        }
        oqVar.setOutsideTouchable(true);
        oqVar.setTouchInterceptor(this.L);
        if (this.w) {
            oqVar.setOverlapAnchor(this.s);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = V;
            if (method3 != null) {
                try {
                    method3.invoke(oqVar, this.Q);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            mj6.a(oqVar, this.Q);
        }
        oqVar.showAsDropDown(this.I, this.f, this.h, this.x);
        this.c.setSelection(-1);
        if ((!this.R || this.c.isInTouchMode()) && (jx3Var = this.c) != null) {
            jx3Var.setListSelectionHidden(true);
            jx3Var.requestLayout();
        }
        if (!this.R) {
            this.O.post(this.N);
        }
    }

    public final void i(Drawable drawable) {
        this.S.setBackgroundDrawable(drawable);
    }

    public final void j(int i) {
        this.h = i;
        this.r = true;
    }

    public final int m() {
        if (!this.r) {
            return 0;
        }
        return this.h;
    }

    public void n(ListAdapter listAdapter) {
        s83 s83Var = this.H;
        if (s83Var == null) {
            this.H = new s83(this, (byte) 1);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(s83Var);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.H);
        }
        jx3 jx3Var = this.c;
        if (jx3Var != null) {
            jx3Var.setAdapter(this.b);
        }
    }

    public jx3 p(Context context, boolean z) {
        return new jx3(context, z);
    }

    public final void q(int i) {
        Drawable background = this.S.getBackground();
        if (background != null) {
            Rect rect = this.P;
            background.getPadding(rect);
            this.e = rect.left + rect.right + i;
            return;
        }
        this.e = i;
    }
}
