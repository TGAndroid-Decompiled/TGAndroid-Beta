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
public class dv1 extends FrameLayout implements ka4, tue {
    public static final int[] M = {2131232369, 2131231513, 2131231515, 2131232197, 2131232197};
    public static final int[] N = {0};
    public static final int[] O = {1, 2, 3, 4};
    public static final RectF P = new RectF();
    public float H;
    public float I;
    public float J;
    public final Paint K;
    public int L;
    public final yy[] a;
    public final View.OnClickListener[] b;
    public final xl1[] c;
    public cv1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final wue h;
    public final en0 n;
    public final um0 r;
    public boolean s;
    public cn0 w;
    public final zn0 x;
    public final zn0 y;

    public dv1(Context context, wue wueVar, um0 um0Var, en0 en0Var) {
        super(context);
        this.a = new yy[5];
        this.b = new View.OnClickListener[5];
        this.c = new xl1[5];
        this.f = new HashSet();
        t43 t43Var = t43.h;
        this.x = new zn0(99, this, t43Var, 320L, false);
        this.y = new zn0(100, this, t43Var, 320L, false);
        this.K = new Paint(1);
        this.L = 0;
        this.n = en0Var;
        this.r = um0Var;
        this.h = wueVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        jk jkVar = yqf.a;
        frameLayout.setOutlineProvider(new wqf(0, pm.M(22.0f)));
        addView(frameLayout, g2i.e(-1, 44, 16));
    }

    @Override
    public final void G0(float f, int i) {
        yy yyVar;
        wj5 wj5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            yy[] yyVarArr = this.a;
            if (i2 < yyVarArr.length && (yyVar = yyVarArr[i2]) != null && i3 == 1 && ((zn0) yyVar.d).f) {
                xl1 xl1Var = this.c[i2];
                if (xl1Var != null) {
                    final zu1 zu1Var = (zu1) yyVar.c;
                    boolean z = yyVar.b;
                    byte b = xl1Var.a;
                    final wu1 wu1Var = xl1Var.b;
                    switch (b) {
                        case 28:
                            if (wu1Var.c1 == null && !z && (((wj5Var = wu1Var.e1) == null || !wj5Var.c0) && yj5.h.c())) {
                                pm.i3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        zu1 zu1Var2 = zu1Var;
                                        wu1 wu1Var2 = wu1Var;
                                        switch (b2) {
                                            case 0:
                                                if (wu1Var2.getParentActivity() != null) {
                                                    float f2 = wu1Var2.w.f(2).d / pm.p;
                                                    float width = ((zu1Var2.getWidth() / 2.0f) + (wu1Var2.q1.getWidth() - (zu1Var2.getX() + zu1Var2.getWidth()))) / pm.p;
                                                    wj5 wj5Var2 = new wj5(wu1Var2.getParentActivity(), 3);
                                                    wu1Var2.c1 = wj5Var2;
                                                    wj5Var2.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                                                    wu1Var2.c1.l(wu1Var2.P, null);
                                                    wu1Var2.c1.r(false);
                                                    wu1Var2.c1.v(rf6.M0(2131750129, null));
                                                    wu1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    wu1Var2.q1.addView(wu1Var2.c1, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    wj5 wj5Var3 = wu1Var2.c1;
                                                    wj5Var3.u0 = new om1(wu1Var2, (byte) 20);
                                                    wj5Var3.y();
                                                    yj5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (wu1Var2.getParentActivity() != null) {
                                                    float f3 = wu1Var2.w.f(2).d / pm.p;
                                                    float width2 = ((zu1Var2.getWidth() / 2.0f) + (wu1Var2.q1.getWidth() - (zu1Var2.getX() + zu1Var2.getWidth()))) / pm.p;
                                                    wj5 wj5Var4 = new wj5(wu1Var2.getParentActivity(), 3);
                                                    wu1Var2.e1 = wj5Var4;
                                                    wj5Var4.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                                                    wu1Var2.e1.l(wu1Var2.P, null);
                                                    wu1Var2.e1.r(false);
                                                    wu1Var2.e1.w(rf6.M0(2131743837, null), true);
                                                    wu1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    wu1Var2.q1.addView(wu1Var2.e1, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    wj5 wj5Var5 = wu1Var2.e1;
                                                    wj5Var5.u0 = new om1(wu1Var2, (byte) 29);
                                                    wj5Var5.y();
                                                    yj5.f.b();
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
                            if (wu1Var.e1 == null && !z && yj5.f.c()) {
                                pm.i3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        zu1 zu1Var2 = zu1Var;
                                        wu1 wu1Var2 = wu1Var;
                                        switch (b2) {
                                            case 0:
                                                if (wu1Var2.getParentActivity() != null) {
                                                    float f2 = wu1Var2.w.f(2).d / pm.p;
                                                    float width = ((zu1Var2.getWidth() / 2.0f) + (wu1Var2.q1.getWidth() - (zu1Var2.getX() + zu1Var2.getWidth()))) / pm.p;
                                                    wj5 wj5Var2 = new wj5(wu1Var2.getParentActivity(), 3);
                                                    wu1Var2.c1 = wj5Var2;
                                                    wj5Var2.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                                                    wu1Var2.c1.l(wu1Var2.P, null);
                                                    wu1Var2.c1.r(false);
                                                    wu1Var2.c1.v(rf6.M0(2131750129, null));
                                                    wu1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    wu1Var2.q1.addView(wu1Var2.c1, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    wj5 wj5Var3 = wu1Var2.c1;
                                                    wj5Var3.u0 = new om1(wu1Var2, (byte) 20);
                                                    wj5Var3.y();
                                                    yj5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (wu1Var2.getParentActivity() != null) {
                                                    float f3 = wu1Var2.w.f(2).d / pm.p;
                                                    float width2 = ((zu1Var2.getWidth() / 2.0f) + (wu1Var2.q1.getWidth() - (zu1Var2.getX() + zu1Var2.getWidth()))) / pm.p;
                                                    wj5 wj5Var4 = new wj5(wu1Var2.getParentActivity(), 3);
                                                    wu1Var2.e1 = wj5Var4;
                                                    wj5Var4.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                                                    wu1Var2.e1.l(wu1Var2.P, null);
                                                    wu1Var2.e1.r(false);
                                                    wu1Var2.e1.w(rf6.M0(2131743837, null), true);
                                                    wu1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    wu1Var2.q1.addView(wu1Var2.e1, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    wj5 wj5Var5 = wu1Var2.e1;
                                                    wj5Var5.u0 = new om1(wu1Var2, (byte) 29);
                                                    wj5Var5.y();
                                                    yj5.f.b();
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
                yyVar.b = true;
            }
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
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
            yy[] yyVarArr = this.a;
            if (i2 < yyVarArr.length && yyVarArr[i2] != null && i3 == 1) {
                b(true);
                a();
                invalidate();
            }
        }
    }

    public final void a() {
        int[] iArr;
        View childAt;
        int i;
        float f = 0.0f;
        this.I = 0.0f;
        this.J = 0.0f;
        yy[] yyVarArr = this.a;
        for (yy yyVar : yyVarArr) {
            if (yyVar != null) {
                zu1 zu1Var = (zu1) yyVar.c;
                float f2 = ((zn0) yyVar.d).e * this.H;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                zu1Var.setVisibility(i);
                zu1Var.setAlpha(f2);
                zu1Var.setScaleX(pm.V1(0.4f, 1.0f, f2));
                zu1Var.setScaleY(pm.V1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = N;
        yy yyVar2 = yyVarArr[iArr2[0]];
        if (yyVar2 != null) {
            float M2 = ((zn0) yyVar2.d).e * pm.M(54.0f);
            ((zu1) yyVar2.c).setTranslationX(pm.M(1.0f) + this.I);
            this.I += M2;
        }
        int i2 = 0;
        while (true) {
            iArr = O;
            if (i2 >= 4) {
                break;
            }
            yy yyVar3 = yyVarArr[iArr[i2]];
            if (yyVar3 != null) {
                zu1 zu1Var2 = (zu1) yyVar3.c;
                float M3 = ((zn0) yyVar3.d).e * pm.M(54.0f);
                zu1Var2.setTranslationX(((getMeasuredWidth() - zu1Var2.getMeasuredWidth()) - pm.M(1.0f)) - this.J);
                this.J += M3;
            }
            i2++;
        }
        if (this.H < 1.0f) {
            yy yyVar4 = yyVarArr[iArr2[0]];
            if (yyVar4 != null) {
                zu1 zu1Var3 = (zu1) yyVar4.c;
                zu1Var3.setTranslationX(zu1Var3.getTranslationX() - ((1.0f - this.H) * this.I));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                yy yyVar5 = yyVarArr[iArr[i3]];
                if (yyVar5 != null) {
                    zu1 zu1Var4 = (zu1) yyVar5.c;
                    zu1Var4.setTranslationX(((1.0f - this.H) * this.J) + zu1Var4.getTranslationX());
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
            this.I = pm.V1(this.I, measuredWidth - pm.M(3.33f), f5);
            this.J = pm.V1(this.J, (getMeasuredWidth() - f) - pm.M(17.66f), f5);
        }
        cv1 cv1Var = this.d;
        if (cv1Var != null) {
            float f6 = this.I;
            float f7 = this.J;
            ma2 ma2Var = ((pp1) cv1Var).b.Y;
            ma2Var.J = f6;
            ma2Var.K = f7;
            ma2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = pm.M(7.0f);
        int M3 = pm.M(7.0f);
        int i = N[0];
        yy[] yyVarArr = this.a;
        yy yyVar = yyVarArr[i];
        if (yyVar != null) {
            M2 += Math.round(((zn0) yyVar.d).e * pm.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            yy yyVar2 = yyVarArr[O[i2]];
            if (yyVar2 != null) {
                M3 = Math.round(((zn0) yyVar2.d).e * pm.M(54.0f)) + M3;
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
            yy[] yyVarArr = this.a;
            if (i < yyVarArr.length) {
                if (yyVarArr[i] == null) {
                    if (z) {
                        zn0 zn0Var = new zn0((i << 16) | 1, this, t43.h, 300L, false);
                        zu1 d = zu1.d(getContext(), this.n, this.r, this.h, M[i], 48);
                        if (i == 1) {
                            d.setContentDescription(rf6.M0(2131746268, null));
                        } else if (i == 2) {
                            d.setContentDescription(rf6.M0(2131752266, null));
                        } else if (i == 0) {
                            d.setContentDescription(rf6.M0(2131745365, null));
                        } else if (i == 3) {
                            d.setContentDescription(rf6.M0(2131752823, null));
                        }
                        u8i.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new lb(this, i, (byte) 1));
                        addView(d, g2i.c(56.0f, 56));
                        yyVarArr[i] = new yy(d, zn0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((zn0) yyVarArr[i].d).a(z, z2);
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
            float measuredWidth = (getMeasuredWidth() - pm.M(10.0f)) - this.J;
            float measuredHeight = getMeasuredHeight() - pm.M(9.0f);
            RectF rectF = P;
            rectF.set(this.I + pm.M(10.0f), pm.M(9.0f), measuredWidth, measuredHeight);
            int i2 = this.L;
            Paint paint = this.K;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, pm.M(19.0f), pm.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = P;
            rectF.set(this.I + pm.M(1.0f), 0.0f, (getMeasuredWidth() - pm.M(1.0f)) - this.J, getMeasuredHeight());
            Rect rect = pm.Q;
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

    public void setOnButtonsTotalWidthChanged(cv1 cv1Var) {
        this.d = cv1Var;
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
        yy[] yyVarArr;
        for (yy yyVar : this.a) {
            if (yyVar != null) {
                ((zu1) yyVar.c).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
