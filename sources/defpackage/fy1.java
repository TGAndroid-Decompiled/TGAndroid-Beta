package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.HashSet;
public class fy1 extends FrameLayout implements hg4, e8c {
    public static final int[] M = {2131232369, 2131231513, 2131231515, 2131232197, 2131232197};
    public static final int[] N = {0};
    public static final int[] O = {1, 2, 3, 4};
    public static final RectF P = new RectF();
    public float H;
    public float I;
    public float J;
    public final Paint K;
    public int L;
    public final tz[] a;
    public final View.OnClickListener[] b;
    public final ho1[] c;
    public ey1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final h8c h;
    public final ko0 n;
    public final ao0 r;
    public boolean s;
    public io0 w;
    public final fp0 x;
    public final fp0 y;

    public fy1(Context context, h8c h8cVar, ao0 ao0Var, ko0 ko0Var) {
        super(context);
        this.a = new tz[5];
        this.b = new View.OnClickListener[5];
        this.c = new ho1[5];
        this.f = new HashSet();
        m93 m93Var = m93.h;
        this.x = new fp0(99, this, m93Var, 320L, false);
        this.y = new fp0(100, this, m93Var, 320L, false);
        this.K = new Paint(1);
        this.L = 0;
        this.n = ko0Var;
        this.r = ao0Var;
        this.h = h8cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        tk tkVar = d5d.a;
        frameLayout.setOutlineProvider(new b5d(0, cn.M(22.0f)));
        addView(frameLayout, mgf.e(-1, 44, 16));
    }

    public final void a() {
        int[] iArr;
        View childAt;
        int i;
        float f = 0.0f;
        this.I = 0.0f;
        this.J = 0.0f;
        tz[] tzVarArr = this.a;
        for (tz tzVar : tzVarArr) {
            if (tzVar != null) {
                by1 by1Var = (by1) tzVar.c;
                float f2 = ((fp0) tzVar.d).e * this.H;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                by1Var.setVisibility(i);
                by1Var.setAlpha(f2);
                by1Var.setScaleX(cn.V1(0.4f, 1.0f, f2));
                by1Var.setScaleY(cn.V1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = N;
        tz tzVar2 = tzVarArr[iArr2[0]];
        if (tzVar2 != null) {
            float M2 = ((fp0) tzVar2.d).e * cn.M(54.0f);
            ((by1) tzVar2.c).setTranslationX(cn.M(1.0f) + this.I);
            this.I += M2;
        }
        int i2 = 0;
        while (true) {
            iArr = O;
            if (i2 >= 4) {
                break;
            }
            tz tzVar3 = tzVarArr[iArr[i2]];
            if (tzVar3 != null) {
                by1 by1Var2 = (by1) tzVar3.c;
                float M3 = ((fp0) tzVar3.d).e * cn.M(54.0f);
                by1Var2.setTranslationX(((getMeasuredWidth() - by1Var2.getMeasuredWidth()) - cn.M(1.0f)) - this.J);
                this.J += M3;
            }
            i2++;
        }
        if (this.H < 1.0f) {
            tz tzVar4 = tzVarArr[iArr2[0]];
            if (tzVar4 != null) {
                by1 by1Var3 = (by1) tzVar4.c;
                by1Var3.setTranslationX(by1Var3.getTranslationX() - ((1.0f - this.H) * this.I));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                tz tzVar5 = tzVarArr[iArr[i3]];
                if (tzVar5 != null) {
                    by1 by1Var4 = (by1) tzVar5.c;
                    by1Var4.setTranslationX(((1.0f - this.H) * this.J) + by1Var4.getTranslationX());
                }
            }
            float f3 = this.I;
            float f4 = this.H;
            this.I = f3 * f4;
            this.J *= f4;
        }
        float f5 = this.y.e;
        if (f5 > 0.0f && getMeasuredWidth() > 0) {
            float measuredWidth = getMeasuredWidth();
            for (int i4 = 0; i4 < getContainer().getChildCount(); i4++) {
                if (this.f.contains(getContainer().getChildAt(i4))) {
                    measuredWidth = Math.min(measuredWidth, childAt.getLeft());
                    f = Math.max(f, childAt.getRight());
                }
            }
            if (measuredWidth > f) {
                f = (measuredWidth + f) / 2.0f;
                measuredWidth = f;
            }
            this.I = cn.V1(this.I, measuredWidth - cn.M(3.33f), f5);
            this.J = cn.V1(this.J, (getMeasuredWidth() - f) - cn.M(17.66f), f5);
        }
        ey1 ey1Var = this.d;
        if (ey1Var != null) {
            float f6 = this.I;
            float f7 = this.J;
            ee2 ee2Var = ((ho1) ey1Var).b.Y;
            ee2Var.J = f6;
            ee2Var.K = f7;
            ee2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = cn.M(7.0f);
        int M3 = cn.M(7.0f);
        int i = N[0];
        tz[] tzVarArr = this.a;
        tz tzVar = tzVarArr[i];
        if (tzVar != null) {
            M2 += Math.round(((fp0) tzVar.d).e * cn.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            tz tzVar2 = tzVarArr[O[i2]];
            if (tzVar2 != null) {
                M3 = Math.round(((fp0) tzVar2.d).e * cn.M(54.0f)) + M3;
            }
        }
        FrameLayout frameLayout = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
        if (marginLayoutParams.leftMargin != M2 || marginLayoutParams.rightMargin != M3) {
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M3;
            if (z) {
                frameLayout.requestLayout();
            }
        }
    }

    public final void c(int i, boolean z, boolean z2) {
        if (i >= 0) {
            tz[] tzVarArr = this.a;
            if (i < tzVarArr.length) {
                if (tzVarArr[i] == null) {
                    if (z) {
                        fp0 fp0Var = new fp0((i << 16) | 1, this, m93.h, 300L, false);
                        by1 d = by1.d(getContext(), this.n, this.r, this.h, M[i], 48);
                        if (i == 1) {
                            d.setContentDescription(xo6.M0(2131746298, null));
                        } else if (i == 2) {
                            d.setContentDescription(xo6.M0(2131752266, null));
                        } else if (i == 0) {
                            d.setContentDescription(xo6.M0(2131745395, null));
                        } else if (i == 3) {
                            d.setContentDescription(xo6.M0(2131752823, null));
                        }
                        anf.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new lb(this, i, (byte) 1));
                        addView(d, mgf.c(56.0f, 56));
                        tzVarArr[i] = new tz(d, fp0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((fp0) tzVarArr[i].d).a(z, z2);
            }
        }
    }

    public final void d(boolean z) {
        boolean z2 = false;
        z2 = false;
        if (getVisibility() == 0 && getContainer().getVisibility() == 0) {
            boolean z3 = false;
            for (int i = 0; i < getContainer().getChildCount(); i++) {
                View childAt = getContainer().getChildAt(i);
                if (this.f.contains(childAt) && childAt.getVisibility() == 0) {
                    z3 = true;
                }
            }
            z2 = z3;
        }
        this.y.a(z2, z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i = (int) (this.H * 255.0f * this.x.e);
        if (i > 0 && !this.s) {
            float measuredWidth = (getMeasuredWidth() - cn.M(10.0f)) - this.J;
            float measuredHeight = getMeasuredHeight() - cn.M(9.0f);
            RectF rectF = P;
            rectF.set(this.I + cn.M(10.0f), cn.M(9.0f), measuredWidth, measuredHeight);
            int i2 = this.L;
            Paint paint = this.K;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, cn.M(19.0f), cn.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = P;
            rectF.set(this.I + cn.M(1.0f), 0.0f, (getMeasuredWidth() - cn.M(1.0f)) - this.J, getMeasuredHeight());
            Rect rect = cn.Q;
            rectF.round(rect);
            this.w.setBounds(rect);
            this.w.draw(canvas);
        }
        return super.drawChild(canvas, view, j);
    }

    public FrameLayout getContainer() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        b(false);
        super.onMeasure(i, i2);
        a();
    }

    public void setAccentColor(int i) {
        this.L = i;
    }

    public void setCenterMenuVisible(boolean z) {
        float f;
        this.s = z;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.e.setAlpha(f);
        invalidate();
    }

    public void setOnButtonsTotalWidthChanged(ey1 ey1Var) {
        this.d = ey1Var;
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.H != f) {
            this.H = f;
            a();
            invalidate();
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        d(false);
    }

    @Override
    public final void updateColors() {
        tz[] tzVarArr;
        for (tz tzVar : this.a) {
            if (tzVar != null) {
                ((by1) tzVar.c).updateColors();
            }
        }
    }

    @Override
    public final void v0(float f, int i) {
        tz tzVar;
        ws5 ws5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            tz[] tzVarArr = this.a;
            if (i2 < tzVarArr.length && (tzVar = tzVarArr[i2]) != null && i3 == 1 && ((fp0) tzVar.d).f) {
                ho1 ho1Var = this.c[i2];
                if (ho1Var != null) {
                    final by1 by1Var = (by1) tzVar.c;
                    boolean z = tzVar.b;
                    byte b = ho1Var.a;
                    final yx1 yx1Var = ho1Var.b;
                    switch (b) {
                        case 27:
                            if (yx1Var.c1 == null && !z && (((ws5Var = yx1Var.e1) == null || !ws5Var.c0) && ys5.h.c())) {
                                cn.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        by1 by1Var2 = by1Var;
                                        yx1 yx1Var2 = yx1Var;
                                        switch (b2) {
                                            case 0:
                                                if (yx1Var2.getParentActivity() != null) {
                                                    float f2 = yx1Var2.w.f(2).d / cn.p;
                                                    float width = ((by1Var2.getWidth() / 2.0f) + (yx1Var2.q1.getWidth() - (by1Var2.getX() + by1Var2.getWidth()))) / cn.p;
                                                    ws5 ws5Var2 = new ws5(yx1Var2.getParentActivity(), 3);
                                                    yx1Var2.c1 = ws5Var2;
                                                    ws5Var2.setPadding(cn.M(7.33f), 0, cn.M(7.33f), 0);
                                                    yx1Var2.c1.l(yx1Var2.P, null);
                                                    yx1Var2.c1.r(false);
                                                    yx1Var2.c1.v(xo6.M0(2131750130, null));
                                                    yx1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    yx1Var2.q1.addView(yx1Var2.c1, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ws5 ws5Var3 = yx1Var2.c1;
                                                    ws5Var3.u0 = new xo1(yx1Var2, (byte) 20);
                                                    ws5Var3.y();
                                                    ys5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (yx1Var2.getParentActivity() != null) {
                                                    float f3 = yx1Var2.w.f(2).d / cn.p;
                                                    float width2 = ((by1Var2.getWidth() / 2.0f) + (yx1Var2.q1.getWidth() - (by1Var2.getX() + by1Var2.getWidth()))) / cn.p;
                                                    ws5 ws5Var4 = new ws5(yx1Var2.getParentActivity(), 3);
                                                    yx1Var2.e1 = ws5Var4;
                                                    ws5Var4.setPadding(cn.M(7.33f), 0, cn.M(7.33f), 0);
                                                    yx1Var2.e1.l(yx1Var2.P, null);
                                                    yx1Var2.e1.r(false);
                                                    yx1Var2.e1.w(xo6.M0(2131743870, null), true);
                                                    yx1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    yx1Var2.q1.addView(yx1Var2.e1, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ws5 ws5Var5 = yx1Var2.e1;
                                                    ws5Var5.u0 = new xo1(yx1Var2, (byte) 29);
                                                    ws5Var5.y();
                                                    ys5.f.b();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                }, 400L);
                                break;
                            }
                            break;
                        default:
                            if (yx1Var.e1 == null && !z && ys5.f.c()) {
                                cn.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        by1 by1Var2 = by1Var;
                                        yx1 yx1Var2 = yx1Var;
                                        switch (b2) {
                                            case 0:
                                                if (yx1Var2.getParentActivity() != null) {
                                                    float f2 = yx1Var2.w.f(2).d / cn.p;
                                                    float width = ((by1Var2.getWidth() / 2.0f) + (yx1Var2.q1.getWidth() - (by1Var2.getX() + by1Var2.getWidth()))) / cn.p;
                                                    ws5 ws5Var2 = new ws5(yx1Var2.getParentActivity(), 3);
                                                    yx1Var2.c1 = ws5Var2;
                                                    ws5Var2.setPadding(cn.M(7.33f), 0, cn.M(7.33f), 0);
                                                    yx1Var2.c1.l(yx1Var2.P, null);
                                                    yx1Var2.c1.r(false);
                                                    yx1Var2.c1.v(xo6.M0(2131750130, null));
                                                    yx1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    yx1Var2.q1.addView(yx1Var2.c1, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ws5 ws5Var3 = yx1Var2.c1;
                                                    ws5Var3.u0 = new xo1(yx1Var2, (byte) 20);
                                                    ws5Var3.y();
                                                    ys5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (yx1Var2.getParentActivity() != null) {
                                                    float f3 = yx1Var2.w.f(2).d / cn.p;
                                                    float width2 = ((by1Var2.getWidth() / 2.0f) + (yx1Var2.q1.getWidth() - (by1Var2.getX() + by1Var2.getWidth()))) / cn.p;
                                                    ws5 ws5Var4 = new ws5(yx1Var2.getParentActivity(), 3);
                                                    yx1Var2.e1 = ws5Var4;
                                                    ws5Var4.setPadding(cn.M(7.33f), 0, cn.M(7.33f), 0);
                                                    yx1Var2.e1.l(yx1Var2.P, null);
                                                    yx1Var2.e1.r(false);
                                                    yx1Var2.e1.w(xo6.M0(2131743870, null), true);
                                                    yx1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    yx1Var2.q1.addView(yx1Var2.e1, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ws5 ws5Var5 = yx1Var2.e1;
                                                    ws5Var5.u0 = new xo1(yx1Var2, (byte) 29);
                                                    ws5Var5.y();
                                                    ys5.f.b();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                }, 400L);
                                break;
                            }
                            break;
                    }
                }
                tzVar.b = true;
            }
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 99) {
            invalidate();
            return;
        }
        if (i == 100) {
            a();
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            tz[] tzVarArr = this.a;
            if (i2 < tzVarArr.length && tzVarArr[i2] != null && i3 == 1) {
                b(true);
                a();
                invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
