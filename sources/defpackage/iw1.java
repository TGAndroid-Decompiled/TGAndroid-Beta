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
public class iw1 extends FrameLayout implements ta4, ptb {
    public static final int[] J = {2131232362, 2131231510, 2131231512, 2131232190, 2131232190};
    public static final int[] K = {0};
    public static final int[] L = {1, 2, 3, 4};
    public static final RectF M = new RectF();
    public float E;
    public float F;
    public float G;
    public final Paint H;
    public int I;
    public final ey[] a;
    public final View.OnClickListener[] b;
    public final gm1[] c;
    public hw1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final stb h;
    public final jm0 n;
    public final zl0 r;
    public boolean s;
    public hm0 w;
    public final dn0 x;
    public final dn0 y;

    public iw1(Context context, stb stbVar, zl0 zl0Var, jm0 jm0Var) {
        super(context);
        this.a = new ey[5];
        this.b = new View.OnClickListener[5];
        this.c = new gm1[5];
        this.f = new HashSet();
        k63 k63Var = k63.h;
        this.x = new dn0(99, this, k63Var, 320L, false);
        this.y = new dn0(100, this, k63Var, 320L, false);
        this.H = new Paint(1);
        this.I = 0;
        this.n = jm0Var;
        this.r = zl0Var;
        this.h = stbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        gj gjVar = aoc.a;
        frameLayout.setOutlineProvider(new ync(0, pl.M(22.0f)));
        addView(frameLayout, sye.e(-1, 44, 16));
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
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
            ey[] eyVarArr = this.a;
            if (i2 < eyVarArr.length && eyVarArr[i2] != null && i3 == 1) {
                b(true);
                a();
                invalidate();
            }
        }
    }

    @Override
    public final void G(float f, int i) {
        ey eyVar;
        gk5 gk5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            ey[] eyVarArr = this.a;
            if (i2 < eyVarArr.length && (eyVar = eyVarArr[i2]) != null && i3 == 1 && ((dn0) eyVar.d).f) {
                gm1 gm1Var = this.c[i2];
                if (gm1Var != null) {
                    final ew1 ew1Var = (ew1) eyVar.c;
                    boolean z = eyVar.b;
                    byte b = gm1Var.a;
                    final cw1 cw1Var = gm1Var.b;
                    switch (b) {
                        case 26:
                            if (cw1Var.Y0 == null && !z && (((gk5Var = cw1Var.a1) == null || !gk5Var.W) && ik5.h.c())) {
                                pl.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ew1 ew1Var2 = ew1Var;
                                        cw1 cw1Var2 = cw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (cw1Var2.getParentActivity() != null) {
                                                    float f2 = cw1Var2.w.f(2).d / pl.p;
                                                    float width = ((ew1Var2.getWidth() / 2.0f) + (cw1Var2.m1.getWidth() - (ew1Var2.getX() + ew1Var2.getWidth()))) / pl.p;
                                                    gk5 gk5Var2 = new gk5(cw1Var2.getParentActivity(), 3);
                                                    cw1Var2.a1 = gk5Var2;
                                                    gk5Var2.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
                                                    cw1Var2.a1.l(cw1Var2.L);
                                                    cw1Var2.a1.q(false);
                                                    gk5 gk5Var3 = cw1Var2.a1;
                                                    String M0 = qf6.M0(2131744060, null);
                                                    if (gk5Var3.getMeasuredWidth() < 0) {
                                                        gk5Var3.H = M0;
                                                    } else {
                                                        gk5Var3.I.t(M0, !qf6.a0, true);
                                                    }
                                                    cw1Var2.a1.o(1.0f, (-width) + 7.33f);
                                                    cw1Var2.m1.addView(cw1Var2.a1, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    gk5 gk5Var4 = cw1Var2.a1;
                                                    gk5Var4.r0 = new jn1(cw1Var2, (byte) 11);
                                                    gk5Var4.w();
                                                    ik5.f.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (cw1Var2.getParentActivity() != null) {
                                                    float f3 = cw1Var2.w.f(2).d / pl.p;
                                                    float width2 = ((ew1Var2.getWidth() / 2.0f) + (cw1Var2.m1.getWidth() - (ew1Var2.getX() + ew1Var2.getWidth()))) / pl.p;
                                                    gk5 gk5Var5 = new gk5(cw1Var2.getParentActivity(), 3);
                                                    cw1Var2.Y0 = gk5Var5;
                                                    gk5Var5.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
                                                    cw1Var2.Y0.l(cw1Var2.L);
                                                    cw1Var2.Y0.q(false);
                                                    cw1Var2.Y0.u(qf6.M0(2131750202, null));
                                                    cw1Var2.Y0.o(1.0f, (-width2) + 7.33f);
                                                    cw1Var2.m1.addView(cw1Var2.Y0, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    gk5 gk5Var6 = cw1Var2.Y0;
                                                    gk5Var6.r0 = new jn1(cw1Var2, (byte) 18);
                                                    gk5Var6.w();
                                                    ik5.h.b();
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
                            if (cw1Var.a1 == null && !z && ik5.f.c()) {
                                pl.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ew1 ew1Var2 = ew1Var;
                                        cw1 cw1Var2 = cw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (cw1Var2.getParentActivity() != null) {
                                                    float f2 = cw1Var2.w.f(2).d / pl.p;
                                                    float width = ((ew1Var2.getWidth() / 2.0f) + (cw1Var2.m1.getWidth() - (ew1Var2.getX() + ew1Var2.getWidth()))) / pl.p;
                                                    gk5 gk5Var2 = new gk5(cw1Var2.getParentActivity(), 3);
                                                    cw1Var2.a1 = gk5Var2;
                                                    gk5Var2.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
                                                    cw1Var2.a1.l(cw1Var2.L);
                                                    cw1Var2.a1.q(false);
                                                    gk5 gk5Var3 = cw1Var2.a1;
                                                    String M0 = qf6.M0(2131744060, null);
                                                    if (gk5Var3.getMeasuredWidth() < 0) {
                                                        gk5Var3.H = M0;
                                                    } else {
                                                        gk5Var3.I.t(M0, !qf6.a0, true);
                                                    }
                                                    cw1Var2.a1.o(1.0f, (-width) + 7.33f);
                                                    cw1Var2.m1.addView(cw1Var2.a1, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    gk5 gk5Var4 = cw1Var2.a1;
                                                    gk5Var4.r0 = new jn1(cw1Var2, (byte) 11);
                                                    gk5Var4.w();
                                                    ik5.f.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (cw1Var2.getParentActivity() != null) {
                                                    float f3 = cw1Var2.w.f(2).d / pl.p;
                                                    float width2 = ((ew1Var2.getWidth() / 2.0f) + (cw1Var2.m1.getWidth() - (ew1Var2.getX() + ew1Var2.getWidth()))) / pl.p;
                                                    gk5 gk5Var5 = new gk5(cw1Var2.getParentActivity(), 3);
                                                    cw1Var2.Y0 = gk5Var5;
                                                    gk5Var5.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
                                                    cw1Var2.Y0.l(cw1Var2.L);
                                                    cw1Var2.Y0.q(false);
                                                    cw1Var2.Y0.u(qf6.M0(2131750202, null));
                                                    cw1Var2.Y0.o(1.0f, (-width2) + 7.33f);
                                                    cw1Var2.m1.addView(cw1Var2.Y0, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    gk5 gk5Var6 = cw1Var2.Y0;
                                                    gk5Var6.r0 = new jn1(cw1Var2, (byte) 18);
                                                    gk5Var6.w();
                                                    ik5.h.b();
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
                eyVar.b = true;
            }
        }
    }

    public final void a() {
        int[] iArr;
        View childAt;
        int i;
        float f = 0.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        ey[] eyVarArr = this.a;
        for (ey eyVar : eyVarArr) {
            if (eyVar != null) {
                ew1 ew1Var = (ew1) eyVar.c;
                float f2 = ((dn0) eyVar.d).e * this.E;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                ew1Var.setVisibility(i);
                ew1Var.setAlpha(f2);
                ew1Var.setScaleX(pl.T1(0.4f, 1.0f, f2));
                ew1Var.setScaleY(pl.T1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = K;
        ey eyVar2 = eyVarArr[iArr2[0]];
        if (eyVar2 != null) {
            float M2 = ((dn0) eyVar2.d).e * pl.M(54.0f);
            ((ew1) eyVar2.c).setTranslationX(pl.M(1.0f) + this.F);
            this.F += M2;
        }
        int i2 = 0;
        while (true) {
            iArr = L;
            if (i2 >= 4) {
                break;
            }
            ey eyVar3 = eyVarArr[iArr[i2]];
            if (eyVar3 != null) {
                ew1 ew1Var2 = (ew1) eyVar3.c;
                float M3 = ((dn0) eyVar3.d).e * pl.M(54.0f);
                ew1Var2.setTranslationX(((getMeasuredWidth() - ew1Var2.getMeasuredWidth()) - pl.M(1.0f)) - this.G);
                this.G += M3;
            }
            i2++;
        }
        if (this.E < 1.0f) {
            ey eyVar4 = eyVarArr[iArr2[0]];
            if (eyVar4 != null) {
                ew1 ew1Var3 = (ew1) eyVar4.c;
                ew1Var3.setTranslationX(ew1Var3.getTranslationX() - ((1.0f - this.E) * this.F));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                ey eyVar5 = eyVarArr[iArr[i3]];
                if (eyVar5 != null) {
                    ew1 ew1Var4 = (ew1) eyVar5.c;
                    ew1Var4.setTranslationX(((1.0f - this.E) * this.G) + ew1Var4.getTranslationX());
                }
            }
            float f3 = this.F;
            float f4 = this.E;
            this.F = f3 * f4;
            this.G *= f4;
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
            this.F = pl.T1(this.F, measuredWidth - pl.M(3.33f), f5);
            this.G = pl.T1(this.G, (getMeasuredWidth() - f) - pl.M(17.66f), f5);
        }
        hw1 hw1Var = this.d;
        if (hw1Var != null) {
            float f6 = this.F;
            float f7 = this.G;
            pb2 pb2Var = ((gm1) hw1Var).b.U;
            pb2Var.G = f6;
            pb2Var.H = f7;
            pb2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int i;
        int i2;
        int M2 = pl.M(7.0f);
        int M3 = pl.M(7.0f);
        int i3 = K[0];
        ey[] eyVarArr = this.a;
        ey eyVar = eyVarArr[i3];
        if (eyVar != null) {
            if (((dn0) eyVar.d).f) {
                i2 = pl.M(54.0f);
            } else {
                i2 = 0;
            }
            M2 += i2;
        }
        for (int i4 = 0; i4 < 4; i4++) {
            ey eyVar2 = eyVarArr[L[i4]];
            if (eyVar2 != null) {
                if (((dn0) eyVar2.d).f) {
                    i = pl.M(54.0f);
                } else {
                    i = 0;
                }
                M3 += i;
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
            ey[] eyVarArr = this.a;
            if (i < eyVarArr.length) {
                if (eyVarArr[i] == null) {
                    if (z) {
                        dn0 dn0Var = new dn0((i << 16) | 1, this, k63.h, 300L, false);
                        ew1 d = ew1.d(getContext(), this.n, this.r, this.h, J[i], 48);
                        if (i == 1) {
                            d.setContentDescription(qf6.M0(2131746451, null));
                        } else if (i == 2) {
                            d.setContentDescription(qf6.M0(2131752299, null));
                        } else if (i == 0) {
                            d.setContentDescription(qf6.M0(2131745548, null));
                        } else if (i == 3) {
                            d.setContentDescription(qf6.M0(2131752853, null));
                        }
                        d5f.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new ib(this, i, (byte) 1));
                        addView(d, sye.c(56.0f, 56));
                        eyVarArr[i] = new ey(d, dn0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((dn0) eyVarArr[i].d).a(z, z2);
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
        int i = (int) (this.E * 255.0f * this.x.e);
        if (i > 0 && !this.s) {
            float measuredWidth = (getMeasuredWidth() - pl.M(10.0f)) - this.G;
            float measuredHeight = getMeasuredHeight() - pl.M(9.0f);
            RectF rectF = M;
            rectF.set(this.F + pl.M(10.0f), pl.M(9.0f), measuredWidth, measuredHeight);
            int i2 = this.I;
            Paint paint = this.H;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, pl.M(19.0f), pl.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = M;
            rectF.set(this.F + pl.M(1.0f), 0.0f, (getMeasuredWidth() - pl.M(1.0f)) - this.G, getMeasuredHeight());
            Rect rect = pl.Q;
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
        this.I = i;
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

    public void setOnButtonsTotalWidthChanged(hw1 hw1Var) {
        this.d = hw1Var;
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.E != f) {
            this.E = f;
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
        ey[] eyVarArr;
        for (ey eyVar : this.a) {
            if (eyVar != null) {
                ((ew1) eyVar.c).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
