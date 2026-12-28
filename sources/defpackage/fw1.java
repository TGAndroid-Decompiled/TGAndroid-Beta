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
public class fw1 extends FrameLayout implements kc4, tie {
    public static final int[] M = {2131232369, 2131231513, 2131231515, 2131232197, 2131232197};
    public static final int[] N = {0};
    public static final int[] O = {1, 2, 3, 4};
    public static final RectF P = new RectF();
    public float H;
    public float I;
    public float J;
    public final Paint K;
    public int L;
    public final cz[] a;
    public final View.OnClickListener[] b;
    public final qm1[] c;
    public ew1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final wie h;
    public final kn0 n;
    public final an0 r;
    public boolean s;
    public in0 w;
    public final fo0 x;
    public final fo0 y;

    public fw1(Context context, wie wieVar, an0 an0Var, kn0 kn0Var) {
        super(context);
        this.a = new cz[5];
        this.b = new View.OnClickListener[5];
        this.c = new qm1[5];
        this.f = new HashSet();
        h63 h63Var = h63.h;
        this.x = new fo0(99, this, h63Var, 320L, false);
        this.y = new fo0(100, this, h63Var, 320L, false);
        this.K = new Paint(1);
        this.L = 0;
        this.n = kn0Var;
        this.r = an0Var;
        this.h = wieVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        hk hkVar = xef.a;
        frameLayout.setOutlineProvider(new vef(0, nm.M(22.0f)));
        addView(frameLayout, nqh.e(-1, 44, 16));
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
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
            cz[] czVarArr = this.a;
            if (i2 < czVarArr.length && czVarArr[i2] != null && i3 == 1) {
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
        cz[] czVarArr = this.a;
        for (cz czVar : czVarArr) {
            if (czVar != null) {
                bw1 bw1Var = (bw1) czVar.c;
                float f2 = ((fo0) czVar.d).e * this.H;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                bw1Var.setVisibility(i);
                bw1Var.setAlpha(f2);
                bw1Var.setScaleX(nm.V1(0.4f, 1.0f, f2));
                bw1Var.setScaleY(nm.V1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = N;
        cz czVar2 = czVarArr[iArr2[0]];
        if (czVar2 != null) {
            float M2 = ((fo0) czVar2.d).e * nm.M(54.0f);
            ((bw1) czVar2.c).setTranslationX(nm.M(1.0f) + this.I);
            this.I += M2;
        }
        int i2 = 0;
        while (true) {
            iArr = O;
            if (i2 >= 4) {
                break;
            }
            cz czVar3 = czVarArr[iArr[i2]];
            if (czVar3 != null) {
                bw1 bw1Var2 = (bw1) czVar3.c;
                float M3 = ((fo0) czVar3.d).e * nm.M(54.0f);
                bw1Var2.setTranslationX(((getMeasuredWidth() - bw1Var2.getMeasuredWidth()) - nm.M(1.0f)) - this.J);
                this.J += M3;
            }
            i2++;
        }
        if (this.H < 1.0f) {
            cz czVar4 = czVarArr[iArr2[0]];
            if (czVar4 != null) {
                bw1 bw1Var3 = (bw1) czVar4.c;
                bw1Var3.setTranslationX(bw1Var3.getTranslationX() - ((1.0f - this.H) * this.I));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                cz czVar5 = czVarArr[iArr[i3]];
                if (czVar5 != null) {
                    bw1 bw1Var4 = (bw1) czVar5.c;
                    bw1Var4.setTranslationX(((1.0f - this.H) * this.J) + bw1Var4.getTranslationX());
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
            this.I = nm.V1(this.I, measuredWidth - nm.M(3.33f), f5);
            this.J = nm.V1(this.J, (getMeasuredWidth() - f) - nm.M(17.66f), f5);
        }
        ew1 ew1Var = this.d;
        if (ew1Var != null) {
            float f6 = this.I;
            float f7 = this.J;
            tb2 tb2Var = ((qm1) ew1Var).b.Y;
            tb2Var.J = f6;
            tb2Var.K = f7;
            tb2Var.invalidate();
        }
    }

    @Override
    public final void a0(float f, int i) {
        cz czVar;
        ym5 ym5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            cz[] czVarArr = this.a;
            if (i2 < czVarArr.length && (czVar = czVarArr[i2]) != null && i3 == 1 && ((fo0) czVar.d).f) {
                qm1 qm1Var = this.c[i2];
                if (qm1Var != null) {
                    final bw1 bw1Var = (bw1) czVar.c;
                    boolean z = czVar.b;
                    byte b = qm1Var.a;
                    final yv1 yv1Var = qm1Var.b;
                    switch (b) {
                        case 27:
                            if (yv1Var.c1 == null && !z && (((ym5Var = yv1Var.e1) == null || !ym5Var.c0) && an5.h.c())) {
                                nm.i3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        bw1 bw1Var2 = bw1Var;
                                        yv1 yv1Var2 = yv1Var;
                                        switch (b2) {
                                            case 0:
                                                if (yv1Var2.getParentActivity() != null) {
                                                    float f2 = yv1Var2.w.f(2).d / nm.p;
                                                    float width = ((bw1Var2.getWidth() / 2.0f) + (yv1Var2.q1.getWidth() - (bw1Var2.getX() + bw1Var2.getWidth()))) / nm.p;
                                                    ym5 ym5Var2 = new ym5(yv1Var2.getParentActivity(), 3);
                                                    yv1Var2.c1 = ym5Var2;
                                                    ym5Var2.setPadding(nm.M(7.33f), 0, nm.M(7.33f), 0);
                                                    yv1Var2.c1.l(yv1Var2.P, null);
                                                    yv1Var2.c1.r(false);
                                                    yv1Var2.c1.v(ki6.M0(2131750129, null));
                                                    yv1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    yv1Var2.q1.addView(yv1Var2.c1, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ym5 ym5Var3 = yv1Var2.c1;
                                                    ym5Var3.u0 = new gn1(yv1Var2, (byte) 20);
                                                    ym5Var3.y();
                                                    an5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (yv1Var2.getParentActivity() != null) {
                                                    float f3 = yv1Var2.w.f(2).d / nm.p;
                                                    float width2 = ((bw1Var2.getWidth() / 2.0f) + (yv1Var2.q1.getWidth() - (bw1Var2.getX() + bw1Var2.getWidth()))) / nm.p;
                                                    ym5 ym5Var4 = new ym5(yv1Var2.getParentActivity(), 3);
                                                    yv1Var2.e1 = ym5Var4;
                                                    ym5Var4.setPadding(nm.M(7.33f), 0, nm.M(7.33f), 0);
                                                    yv1Var2.e1.l(yv1Var2.P, null);
                                                    yv1Var2.e1.r(false);
                                                    yv1Var2.e1.w(ki6.M0(2131743873, null), true);
                                                    yv1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    yv1Var2.q1.addView(yv1Var2.e1, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ym5 ym5Var5 = yv1Var2.e1;
                                                    ym5Var5.u0 = new gn1(yv1Var2, (byte) 29);
                                                    ym5Var5.y();
                                                    an5.f.b();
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
                            if (yv1Var.e1 == null && !z && an5.f.c()) {
                                nm.i3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        bw1 bw1Var2 = bw1Var;
                                        yv1 yv1Var2 = yv1Var;
                                        switch (b2) {
                                            case 0:
                                                if (yv1Var2.getParentActivity() != null) {
                                                    float f2 = yv1Var2.w.f(2).d / nm.p;
                                                    float width = ((bw1Var2.getWidth() / 2.0f) + (yv1Var2.q1.getWidth() - (bw1Var2.getX() + bw1Var2.getWidth()))) / nm.p;
                                                    ym5 ym5Var2 = new ym5(yv1Var2.getParentActivity(), 3);
                                                    yv1Var2.c1 = ym5Var2;
                                                    ym5Var2.setPadding(nm.M(7.33f), 0, nm.M(7.33f), 0);
                                                    yv1Var2.c1.l(yv1Var2.P, null);
                                                    yv1Var2.c1.r(false);
                                                    yv1Var2.c1.v(ki6.M0(2131750129, null));
                                                    yv1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    yv1Var2.q1.addView(yv1Var2.c1, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ym5 ym5Var3 = yv1Var2.c1;
                                                    ym5Var3.u0 = new gn1(yv1Var2, (byte) 20);
                                                    ym5Var3.y();
                                                    an5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (yv1Var2.getParentActivity() != null) {
                                                    float f3 = yv1Var2.w.f(2).d / nm.p;
                                                    float width2 = ((bw1Var2.getWidth() / 2.0f) + (yv1Var2.q1.getWidth() - (bw1Var2.getX() + bw1Var2.getWidth()))) / nm.p;
                                                    ym5 ym5Var4 = new ym5(yv1Var2.getParentActivity(), 3);
                                                    yv1Var2.e1 = ym5Var4;
                                                    ym5Var4.setPadding(nm.M(7.33f), 0, nm.M(7.33f), 0);
                                                    yv1Var2.e1.l(yv1Var2.P, null);
                                                    yv1Var2.e1.r(false);
                                                    yv1Var2.e1.w(ki6.M0(2131743873, null), true);
                                                    yv1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    yv1Var2.q1.addView(yv1Var2.e1, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ym5 ym5Var5 = yv1Var2.e1;
                                                    ym5Var5.u0 = new gn1(yv1Var2, (byte) 29);
                                                    ym5Var5.y();
                                                    an5.f.b();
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
                czVar.b = true;
            }
        }
    }

    public final void b(boolean z) {
        int M2 = nm.M(7.0f);
        int M3 = nm.M(7.0f);
        int i = N[0];
        cz[] czVarArr = this.a;
        cz czVar = czVarArr[i];
        if (czVar != null) {
            M2 += Math.round(((fo0) czVar.d).e * nm.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            cz czVar2 = czVarArr[O[i2]];
            if (czVar2 != null) {
                M3 = Math.round(((fo0) czVar2.d).e * nm.M(54.0f)) + M3;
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
            cz[] czVarArr = this.a;
            if (i < czVarArr.length) {
                if (czVarArr[i] == null) {
                    if (z) {
                        fo0 fo0Var = new fo0((i << 16) | 1, this, h63.h, 300L, false);
                        bw1 d = bw1.d(getContext(), this.n, this.r, this.h, M[i], 48);
                        if (i == 1) {
                            d.setContentDescription(ki6.M0(2131746301, null));
                        } else if (i == 2) {
                            d.setContentDescription(ki6.M0(2131752266, null));
                        } else if (i == 0) {
                            d.setContentDescription(ki6.M0(2131745398, null));
                        } else if (i == 3) {
                            d.setContentDescription(ki6.M0(2131752823, null));
                        }
                        cxh.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new jb(this, i, (byte) 1));
                        addView(d, nqh.c(56.0f, 56));
                        czVarArr[i] = new cz(d, fo0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((fo0) czVarArr[i].d).a(z, z2);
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
            float measuredWidth = (getMeasuredWidth() - nm.M(10.0f)) - this.J;
            float measuredHeight = getMeasuredHeight() - nm.M(9.0f);
            RectF rectF = P;
            rectF.set(this.I + nm.M(10.0f), nm.M(9.0f), measuredWidth, measuredHeight);
            int i2 = this.L;
            Paint paint = this.K;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, nm.M(19.0f), nm.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = P;
            rectF.set(this.I + nm.M(1.0f), 0.0f, (getMeasuredWidth() - nm.M(1.0f)) - this.J, getMeasuredHeight());
            Rect rect = nm.Q;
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

    public void setOnButtonsTotalWidthChanged(ew1 ew1Var) {
        this.d = ew1Var;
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
        cz[] czVarArr;
        for (cz czVar : this.a) {
            if (czVar != null) {
                ((bw1) czVar.c).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
