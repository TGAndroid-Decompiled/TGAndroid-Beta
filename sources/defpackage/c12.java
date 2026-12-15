package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class c12 extends FrameLayout implements qb4 {
    public static final int[] s = {2131232196, 2131232534, 2131231768, 2131232698, 2131231856, 2131232534, 2131232534};
    public final String[] a;
    public final cyb b;
    public final km0 c;
    public final tm0 d;
    public final y37[] e;
    public final b12[] f;
    public i61 h;
    public j61 n;
    public int r;

    public c12(Context context, cyb cybVar, km0 km0Var, tm0 tm0Var) {
        super(context);
        this.a = new String[]{ki6.M0(2131753938, null), ki6.M0(2131754810, null), ki6.M0(2131754837, null), ki6.M0(2131754785, null), ki6.M0(2131754799, null), ki6.M0(2131754773, null), ki6.M0(2131754774, null)};
        this.e = new y37[7];
        this.f = new b12[7];
        this.r = 83;
        this.d = tm0Var;
        this.c = km0Var;
        this.b = cybVar;
    }

    public final void a() {
        int i;
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            y37[] y37VarArr = this.e;
            if (i2 < y37VarArr.length) {
                y37 y37Var = y37VarArr[i2];
                if (y37Var != null) {
                    kw1 kw1Var = (kw1) y37Var.b;
                    float f2 = ((on0) y37Var.c).e;
                    float f3 = ((on0) y37Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    kw1Var.setVisibility(i);
                    kw1Var.setAlpha(f2);
                    kw1Var.setScaleX(bm.U1(0.7f, 1.0f, f2));
                    kw1Var.setScaleY(bm.U1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        kw1Var.setTranslationY(((1.0f - f2) * bm.M(80.0f)) - f);
                    }
                    f += (bm.M((f3 * 10.0f) + 10.0f) + bm.M(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final b12 b(int i) {
        b12[] b12VarArr = this.f;
        if (b12VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            b12VarArr[i] = obj;
        }
        return b12VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        y37 y37Var = this.e[i];
        if (y37Var != null) {
            ((kw1) y37Var.b).a(i2, z);
            on0 on0Var = (on0) y37Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            on0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        y37 y37Var = this.e[1];
        if (y37Var != null) {
            ((kw1) y37Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        y37[] y37VarArr = this.e;
        y37 y37Var = y37VarArr[i];
        if (y37Var == null && !z) {
            return;
        }
        if (y37Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = f73.h;
                j = 300;
            } else {
                interpolator = vo.a;
                j = 280;
            }
            on0 on0Var = new on0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = f73.h;
                j2 = 300;
            } else {
                interpolator2 = vo.a;
                j2 = 280;
            }
            on0 on0Var2 = new on0(i6, this, interpolator2, j2, false);
            if (i == 0) {
                i2 = 50;
                i3 = 32;
            } else {
                i2 = 56;
                i3 = 48;
            }
            int i7 = i3;
            Context context = getContext();
            int i8 = s[i];
            cyb cybVar = this.b;
            kw1 kw1Var = new kw1(context, cybVar);
            jw1 d = jw1.d(context, this.d, this.c, cybVar, i8, i7);
            kw1Var.b = d;
            kw1Var.addView(d, l3f.e(i2, i2, 80));
            d.setIconPadding(bm.M(2.0f));
            v9f.b(kw1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            kw1Var.setPivotX(bm.M(f));
            kw1Var.setPivotY(bm.M(f + 8.0f));
            kw1Var.setVisibility(8);
            kw1Var.setContentDescription(this.a[i]);
            kw1Var.setOnClickListener(new lb(this, i, (byte) 2));
            kw1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    on1 on1Var;
                    boolean z3;
                    String M0;
                    j61 j61Var = c12.this.n;
                    if (j61Var != null) {
                        gw1 gw1Var = ((om1) j61Var).b;
                        byte b = i;
                        if (b == 2) {
                            on1Var = new on1(gw1Var, (byte) 1);
                            z3 = true;
                        } else if (b == 3) {
                            on1Var = new on1(gw1Var, (byte) 2);
                            z3 = false;
                        } else if (b == 4) {
                            on1Var = new on1(gw1Var, (byte) 3);
                            z3 = true;
                        } else {
                            return false;
                        }
                        Activity parentActivity = gw1Var.getParentActivity();
                        ir5 parentLayout = gw1Var.getParentLayout();
                        uu1 uu1Var = gw1Var.m1;
                        cyb resourceProvider = gw1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(bm.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(bm.M(200.0f));
                        if (!z3) {
                            M0 = ki6.M0(2131746014, null);
                        } else if (z3) {
                            M0 = ki6.M0(2131746016, null);
                        } else {
                            M0 = ki6.M0(2131746015, null);
                        }
                        c8Var.k(M0, 2131232366, null);
                        c8Var.setOnClickListener(new xn3(on1Var, (byte) 7));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        ktc.b(view, uu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + bm.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (bm.R1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(uu1Var, 51, (int) width, (int) measuredHeight);
                        gw1Var.i9 = o8Var;
                        gw1Var.w6(gw1Var.y1, false);
                        gw1Var.i9.setOnDismissListener(new z6(gw1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                    return false;
                }
            });
            if (i == 6) {
                jw1 jw1Var = kw1Var.b;
                jw1Var.h = -1.0f;
                jw1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                kw1Var.d = true;
                v03 v03Var = kw1Var.c;
                if (v03Var != null) {
                    v03Var.setReverse(true);
                }
            }
            addView(kw1Var, l3f.e(i2, i2 + 8, this.r));
            y37VarArr[i] = new y37(kw1Var, on0Var, on0Var2, false, (byte) 18);
            b12 b12Var = this.f[i];
            if (b12Var != null) {
                kw1Var.a(b12Var.a, false);
                on0Var.a(false, false);
                if (b12Var.a <= 0) {
                    z3 = false;
                }
                on0Var2.a(z3, false);
                kw1Var.c(b12Var.b, false);
                kw1Var.b(b12Var.c, false);
            }
            a();
        }
        ((on0) y37VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(i61 i61Var) {
        this.h = i61Var;
    }

    public void setOnLongClickListener(j61 j61Var) {
        this.n = j61Var;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            y37[] y37VarArr = this.e;
            if (i2 < y37VarArr.length && y37VarArr[i2] != null) {
                if (i3 == 1 || i3 == 2) {
                    a();
                }
            }
        }
    }

    @Override
    public final void E(float f, int i) {
    }
}
