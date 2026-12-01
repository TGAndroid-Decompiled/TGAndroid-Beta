package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class j02 extends FrameLayout implements z94 {
    public static final int[] s = {2131232194, 2131232527, 2131231767, 2131232691, 2131231855, 2131232527, 2131232527};
    public final String[] a;
    public final ysb b;
    public final nl0 c;
    public final wl0 d;
    public final v07[] e;
    public final i02[] f;
    public i51 h;
    public j51 n;
    public int r;

    public j02(Context context, ysb ysbVar, nl0 nl0Var, wl0 wl0Var) {
        super(context);
        this.a = new String[]{ve6.M0(2131753938, null), ve6.M0(2131754810, null), ve6.M0(2131754837, null), ve6.M0(2131754785, null), ve6.M0(2131754799, null), ve6.M0(2131754773, null), ve6.M0(2131754774, null)};
        this.e = new v07[7];
        this.f = new i02[7];
        this.r = 83;
        this.d = wl0Var;
        this.c = nl0Var;
        this.b = ysbVar;
    }

    public final void a() {
        int i;
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            v07[] v07VarArr = this.e;
            if (i2 < v07VarArr.length) {
                v07 v07Var = v07VarArr[i2];
                if (v07Var != null) {
                    rv1 rv1Var = (rv1) v07Var.b;
                    float f2 = ((qm0) v07Var.c).e;
                    float f3 = ((qm0) v07Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    rv1Var.setVisibility(i);
                    rv1Var.setAlpha(f2);
                    rv1Var.setScaleX(gl.S1(0.7f, 1.0f, f2));
                    rv1Var.setScaleY(gl.S1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        rv1Var.setTranslationY(((1.0f - f2) * gl.M(80.0f)) - f);
                    }
                    f += (gl.M((f3 * 10.0f) + 10.0f) + gl.M(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final i02 b(int i) {
        i02[] i02VarArr = this.f;
        if (i02VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            i02VarArr[i] = obj;
        }
        return i02VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        v07 v07Var = this.e[i];
        if (v07Var != null) {
            ((rv1) v07Var.b).a(i2, z);
            qm0 qm0Var = (qm0) v07Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qm0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        v07 v07Var = this.e[1];
        if (v07Var != null) {
            ((rv1) v07Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        v07[] v07VarArr = this.e;
        v07 v07Var = v07VarArr[i];
        if (v07Var == null && !z) {
            return;
        }
        if (v07Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = q53.h;
                j = 300;
            } else {
                interpolator = tn.a;
                j = 280;
            }
            qm0 qm0Var = new qm0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = q53.h;
                j2 = 300;
            } else {
                interpolator2 = tn.a;
                j2 = 280;
            }
            qm0 qm0Var2 = new qm0(i6, this, interpolator2, j2, false);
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
            ysb ysbVar = this.b;
            rv1 rv1Var = new rv1(context, ysbVar);
            qv1 d = qv1.d(context, this.d, this.c, ysbVar, i8, i7);
            rv1Var.b = d;
            rv1Var.addView(d, uxe.e(i2, i2, 80));
            d.setIconPadding(gl.M(2.0f));
            f4f.b(rv1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            rv1Var.setPivotX(gl.M(f));
            rv1Var.setPivotY(gl.M(f + 8.0f));
            rv1Var.setVisibility(8);
            rv1Var.setContentDescription(this.a[i]);
            rv1Var.setOnClickListener(new hb(this, i, (byte) 2));
            rv1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    vm1 vm1Var;
                    boolean z3;
                    String M0;
                    j51 j51Var = j02.this.n;
                    if (j51Var != null) {
                        ov1 ov1Var = ((sl1) j51Var).b;
                        byte b = i;
                        if (b == 2) {
                            vm1Var = new vm1(ov1Var, (byte) 0);
                            z3 = true;
                        } else if (b == 3) {
                            vm1Var = new vm1(ov1Var, (byte) 1);
                            z3 = false;
                        } else if (b == 4) {
                            vm1Var = new vm1(ov1Var, (byte) 2);
                            z3 = true;
                        }
                        Activity parentActivity = ov1Var.getParentActivity();
                        xn5 parentLayout = ov1Var.getParentLayout();
                        cu1 cu1Var = ov1Var.m1;
                        ysb resourceProvider = ov1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(gl.M(200.0f));
                        a8 a8Var = new a8(0, resourceProvider, parentActivity, true, true);
                        a8Var.setMinimumWidth(gl.M(200.0f));
                        if (!z3) {
                            M0 = ve6.M0(2131746091, null);
                        } else if (z3) {
                            M0 = ve6.M0(2131746093, null);
                        } else {
                            M0 = ve6.M0(2131746092, null);
                        }
                        a8Var.j(M0, 2131232364, null);
                        a8Var.setOnClickListener(new im3(vm1Var, (byte) 6));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
                        m8Var.setInputMethodMode(2);
                        m8Var.setSoftInputMode(0);
                        m8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        aoc.b(view, cu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + gl.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (gl.P1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        m8Var.showAtLocation(cu1Var, 51, (int) width, (int) measuredHeight);
                        ov1Var.i9 = m8Var;
                        ov1Var.w6(ov1Var.y1, false);
                        ov1Var.i9.setOnDismissListener(new x6(ov1Var, (byte) 2));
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
                qv1 qv1Var = rv1Var.b;
                qv1Var.h = -1.0f;
                qv1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                rv1Var.d = true;
                iz2 iz2Var = rv1Var.c;
                if (iz2Var != null) {
                    iz2Var.setReverse(true);
                }
            }
            addView(rv1Var, uxe.e(i2, i2 + 8, this.r));
            v07VarArr[i] = new v07(rv1Var, qm0Var, qm0Var2, false, (byte) 18);
            i02 i02Var = this.f[i];
            if (i02Var != null) {
                rv1Var.a(i02Var.a, false);
                qm0Var.a(false, false);
                if (i02Var.a <= 0) {
                    z3 = false;
                }
                qm0Var2.a(z3, false);
                rv1Var.c(i02Var.b, false);
                rv1Var.b(i02Var.c, false);
            }
            a();
        }
        ((qm0) v07VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(i51 i51Var) {
        this.h = i51Var;
    }

    public void setOnLongClickListener(j51 j51Var) {
        this.n = j51Var;
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            v07[] v07VarArr = this.e;
            if (i2 < v07VarArr.length && v07VarArr[i2] != null) {
                if (i3 == 1 || i3 == 2) {
                    a();
                }
            }
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
