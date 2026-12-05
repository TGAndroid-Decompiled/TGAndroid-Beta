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
public class hw1 extends FrameLayout implements sa4, evb {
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
    public final hm1[] c;
    public gw1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final hvb h;
    public final jm0 n;
    public final zl0 r;
    public boolean s;
    public hm0 w;
    public final dn0 x;
    public final dn0 y;

    public hw1(Context context, hvb hvbVar, zl0 zl0Var, jm0 jm0Var) {
        super(context);
        this.a = new ey[5];
        this.b = new View.OnClickListener[5];
        this.c = new hm1[5];
        this.f = new HashSet();
        j63 j63Var = j63.h;
        this.x = new dn0(99, this, j63Var, 320L, false);
        this.y = new dn0(100, this, j63Var, 320L, false);
        this.H = new Paint(1);
        this.I = 0;
        this.n = jm0Var;
        this.r = zl0Var;
        this.h = hvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        gj gjVar = ppc.a;
        frameLayout.setOutlineProvider(new npc(0, pl.M(22.0f)));
        addView(frameLayout, j0f.e(-1, 44, 16));
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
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
    public final void J(float f, int i) {
        ey eyVar;
        ok5 ok5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            ey[] eyVarArr = this.a;
            if (i2 < eyVarArr.length && (eyVar = eyVarArr[i2]) != null && i3 == 1 && ((dn0) eyVar.d).f) {
                hm1 hm1Var = this.c[i2];
                if (hm1Var != null) {
                    final dw1 dw1Var = (dw1) eyVar.c;
                    boolean z = eyVar.b;
                    byte b = hm1Var.a;
                    final bw1 bw1Var = hm1Var.b;
                    switch (b) {
                        case 26:
                            if (bw1Var.Y0 == null && !z && (((ok5Var = bw1Var.a1) == null || !ok5Var.W) && qk5.h.c())) {
                                pl.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        dw1 dw1Var2 = dw1Var;
                                        bw1 bw1Var2 = bw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (bw1Var2.getParentActivity() != null) {
                                                    float f2 = bw1Var2.w.f(2).d / pl.p;
                                                    float width = ((dw1Var2.getWidth() / 2.0f) + (bw1Var2.m1.getWidth() - (dw1Var2.getX() + dw1Var2.getWidth()))) / pl.p;
                                                    ok5 ok5Var2 = new ok5(bw1Var2.getParentActivity(), 3);
                                                    bw1Var2.Y0 = ok5Var2;
                                                    ok5Var2.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
                                                    bw1Var2.Y0.l(bw1Var2.L);
                                                    bw1Var2.Y0.q(false);
                                                    bw1Var2.Y0.u(ag6.M0(2131750202, null));
                                                    bw1Var2.Y0.o(1.0f, (-width) + 7.33f);
                                                    bw1Var2.m1.addView(bw1Var2.Y0, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ok5 ok5Var3 = bw1Var2.Y0;
                                                    ok5Var3.r0 = new hn1(bw1Var2, (byte) 19);
                                                    ok5Var3.w();
                                                    qk5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (bw1Var2.getParentActivity() != null) {
                                                    float f3 = bw1Var2.w.f(2).d / pl.p;
                                                    float width2 = ((dw1Var2.getWidth() / 2.0f) + (bw1Var2.m1.getWidth() - (dw1Var2.getX() + dw1Var2.getWidth()))) / pl.p;
                                                    ok5 ok5Var4 = new ok5(bw1Var2.getParentActivity(), 3);
                                                    bw1Var2.a1 = ok5Var4;
                                                    ok5Var4.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
                                                    bw1Var2.a1.l(bw1Var2.L);
                                                    bw1Var2.a1.q(false);
                                                    ok5 ok5Var5 = bw1Var2.a1;
                                                    String M0 = ag6.M0(2131744018, null);
                                                    if (ok5Var5.getMeasuredWidth() < 0) {
                                                        ok5Var5.H = M0;
                                                    } else {
                                                        ok5Var5.I.t(M0, !ag6.a0, true);
                                                    }
                                                    bw1Var2.a1.o(1.0f, (-width2) + 7.33f);
                                                    bw1Var2.m1.addView(bw1Var2.a1, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ok5 ok5Var6 = bw1Var2.a1;
                                                    ok5Var6.r0 = new hn1(bw1Var2, (byte) 28);
                                                    ok5Var6.w();
                                                    qk5.f.b();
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
                            if (bw1Var.a1 == null && !z && qk5.f.c()) {
                                pl.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        dw1 dw1Var2 = dw1Var;
                                        bw1 bw1Var2 = bw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (bw1Var2.getParentActivity() != null) {
                                                    float f2 = bw1Var2.w.f(2).d / pl.p;
                                                    float width = ((dw1Var2.getWidth() / 2.0f) + (bw1Var2.m1.getWidth() - (dw1Var2.getX() + dw1Var2.getWidth()))) / pl.p;
                                                    ok5 ok5Var2 = new ok5(bw1Var2.getParentActivity(), 3);
                                                    bw1Var2.Y0 = ok5Var2;
                                                    ok5Var2.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
                                                    bw1Var2.Y0.l(bw1Var2.L);
                                                    bw1Var2.Y0.q(false);
                                                    bw1Var2.Y0.u(ag6.M0(2131750202, null));
                                                    bw1Var2.Y0.o(1.0f, (-width) + 7.33f);
                                                    bw1Var2.m1.addView(bw1Var2.Y0, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ok5 ok5Var3 = bw1Var2.Y0;
                                                    ok5Var3.r0 = new hn1(bw1Var2, (byte) 19);
                                                    ok5Var3.w();
                                                    qk5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (bw1Var2.getParentActivity() != null) {
                                                    float f3 = bw1Var2.w.f(2).d / pl.p;
                                                    float width2 = ((dw1Var2.getWidth() / 2.0f) + (bw1Var2.m1.getWidth() - (dw1Var2.getX() + dw1Var2.getWidth()))) / pl.p;
                                                    ok5 ok5Var4 = new ok5(bw1Var2.getParentActivity(), 3);
                                                    bw1Var2.a1 = ok5Var4;
                                                    ok5Var4.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
                                                    bw1Var2.a1.l(bw1Var2.L);
                                                    bw1Var2.a1.q(false);
                                                    ok5 ok5Var5 = bw1Var2.a1;
                                                    String M0 = ag6.M0(2131744018, null);
                                                    if (ok5Var5.getMeasuredWidth() < 0) {
                                                        ok5Var5.H = M0;
                                                    } else {
                                                        ok5Var5.I.t(M0, !ag6.a0, true);
                                                    }
                                                    bw1Var2.a1.o(1.0f, (-width2) + 7.33f);
                                                    bw1Var2.m1.addView(bw1Var2.a1, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ok5 ok5Var6 = bw1Var2.a1;
                                                    ok5Var6.r0 = new hn1(bw1Var2, (byte) 28);
                                                    ok5Var6.w();
                                                    qk5.f.b();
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
                dw1 dw1Var = (dw1) eyVar.c;
                float f2 = ((dn0) eyVar.d).e * this.E;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                dw1Var.setVisibility(i);
                dw1Var.setAlpha(f2);
                dw1Var.setScaleX(pl.T1(0.4f, 1.0f, f2));
                dw1Var.setScaleY(pl.T1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = K;
        ey eyVar2 = eyVarArr[iArr2[0]];
        if (eyVar2 != null) {
            float M2 = ((dn0) eyVar2.d).e * pl.M(54.0f);
            ((dw1) eyVar2.c).setTranslationX(pl.M(1.0f) + this.F);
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
                dw1 dw1Var2 = (dw1) eyVar3.c;
                float M3 = ((dn0) eyVar3.d).e * pl.M(54.0f);
                dw1Var2.setTranslationX(((getMeasuredWidth() - dw1Var2.getMeasuredWidth()) - pl.M(1.0f)) - this.G);
                this.G += M3;
            }
            i2++;
        }
        if (this.E < 1.0f) {
            ey eyVar4 = eyVarArr[iArr2[0]];
            if (eyVar4 != null) {
                dw1 dw1Var3 = (dw1) eyVar4.c;
                dw1Var3.setTranslationX(dw1Var3.getTranslationX() - ((1.0f - this.E) * this.F));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                ey eyVar5 = eyVarArr[iArr[i3]];
                if (eyVar5 != null) {
                    dw1 dw1Var4 = (dw1) eyVar5.c;
                    dw1Var4.setTranslationX(((1.0f - this.E) * this.G) + dw1Var4.getTranslationX());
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
        gw1 gw1Var = this.d;
        if (gw1Var != null) {
            float f6 = this.F;
            float f7 = this.G;
            ob2 ob2Var = ((hm1) gw1Var).b.U;
            ob2Var.G = f6;
            ob2Var.H = f7;
            ob2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = pl.M(7.0f);
        int M3 = pl.M(7.0f);
        int i = K[0];
        ey[] eyVarArr = this.a;
        ey eyVar = eyVarArr[i];
        if (eyVar != null) {
            M2 += Math.round(((dn0) eyVar.d).e * pl.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            ey eyVar2 = eyVarArr[L[i2]];
            if (eyVar2 != null) {
                M3 = Math.round(((dn0) eyVar2.d).e * pl.M(54.0f)) + M3;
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
                        dn0 dn0Var = new dn0((i << 16) | 1, this, j63.h, 300L, false);
                        dw1 d = dw1.d(getContext(), this.n, this.r, this.h, J[i], 48);
                        if (i == 1) {
                            d.setContentDescription(ag6.M0(2131746411, null));
                        } else if (i == 2) {
                            d.setContentDescription(ag6.M0(2131752299, null));
                        } else if (i == 0) {
                            d.setContentDescription(ag6.M0(2131745508, null));
                        } else if (i == 3) {
                            d.setContentDescription(ag6.M0(2131752853, null));
                        }
                        x6f.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new ib(this, i, (byte) 1));
                        addView(d, j0f.c(56.0f, 56));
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

    public void setOnButtonsTotalWidthChanged(gw1 gw1Var) {
        this.d = gw1Var;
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
                ((dw1) eyVar.c).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
