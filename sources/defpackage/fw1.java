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
public class fw1 extends FrameLayout implements v94, tqb {
    public static final int[] J = {2131232360, 2131231508, 2131231510, 2131232188, 2131232188};
    public static final int[] K = {0};
    public static final int[] L = {1, 2, 3, 4};
    public static final RectF M = new RectF();
    public float E;
    public float F;
    public float G;
    public final Paint H;
    public int I;
    public final ry[] a;
    public final View.OnClickListener[] b;
    public final em1[] c;
    public ew1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final wqb h;
    public final lm0 n;
    public final bm0 r;
    public boolean s;
    public jm0 w;
    public final fn0 x;
    public final fn0 y;

    public fw1(Context context, wqb wqbVar, bm0 bm0Var, lm0 lm0Var) {
        super(context);
        this.a = new ry[5];
        this.b = new View.OnClickListener[5];
        this.c = new em1[5];
        this.f = new HashSet();
        r53 r53Var = r53.h;
        this.x = new fn0(99, this, r53Var, 320L, false);
        this.y = new fn0(100, this, r53Var, 320L, false);
        this.H = new Paint(1);
        this.I = 0;
        this.n = lm0Var;
        this.r = bm0Var;
        this.h = wqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        yj yjVar = blc.a;
        frameLayout.setOutlineProvider(new zkc(0, hm.L(22.0f)));
        addView(frameLayout, dve.e(-1, 44, 16));
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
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
            ry[] ryVarArr = this.a;
            if (i2 < ryVarArr.length && ryVarArr[i2] != null && i3 == 1) {
                b(true);
                a();
                invalidate();
            }
        }
    }

    @Override
    public final void X(float f, int i) {
        ry ryVar;
        ei5 ei5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            ry[] ryVarArr = this.a;
            if (i2 < ryVarArr.length && (ryVar = ryVarArr[i2]) != null && i3 == 1 && ((fn0) ryVar.d).f) {
                em1 em1Var = this.c[i2];
                if (em1Var != null) {
                    final bw1 bw1Var = (bw1) ryVar.c;
                    boolean z = ryVar.b;
                    byte b = em1Var.a;
                    final zv1 zv1Var = em1Var.b;
                    switch (b) {
                        case 26:
                            if (zv1Var.Y0 == null && !z && (((ei5Var = zv1Var.a1) == null || !ei5Var.W) && gi5.h.c())) {
                                hm.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        bw1 bw1Var2 = bw1Var;
                                        zv1 zv1Var2 = zv1Var;
                                        switch (b2) {
                                            case 0:
                                                if (zv1Var2.getParentActivity() != null) {
                                                    float f2 = zv1Var2.w.f(2).d / hm.p;
                                                    float width = ((bw1Var2.getWidth() / 2.0f) + (zv1Var2.m1.getWidth() - (bw1Var2.getX() + bw1Var2.getWidth()))) / hm.p;
                                                    ei5 ei5Var2 = new ei5(zv1Var2.getParentActivity(), 3);
                                                    zv1Var2.a1 = ei5Var2;
                                                    ei5Var2.setPadding(hm.L(7.33f), 0, hm.L(7.33f), 0);
                                                    zv1Var2.a1.l(zv1Var2.L);
                                                    zv1Var2.a1.q(false);
                                                    ei5 ei5Var3 = zv1Var2.a1;
                                                    String M0 = nd6.M0(2131744045, null);
                                                    if (ei5Var3.getMeasuredWidth() < 0) {
                                                        ei5Var3.H = M0;
                                                    } else {
                                                        ei5Var3.I.t(M0, !nd6.a0, true);
                                                    }
                                                    zv1Var2.a1.o(1.0f, (-width) + 7.33f);
                                                    zv1Var2.m1.addView(zv1Var2.a1, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ei5 ei5Var4 = zv1Var2.a1;
                                                    ei5Var4.r0 = new hn1(zv1Var2, (byte) 26);
                                                    ei5Var4.w();
                                                    gi5.f.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (zv1Var2.getParentActivity() != null) {
                                                    float f3 = zv1Var2.w.f(2).d / hm.p;
                                                    float width2 = ((bw1Var2.getWidth() / 2.0f) + (zv1Var2.m1.getWidth() - (bw1Var2.getX() + bw1Var2.getWidth()))) / hm.p;
                                                    ei5 ei5Var5 = new ei5(zv1Var2.getParentActivity(), 3);
                                                    zv1Var2.Y0 = ei5Var5;
                                                    ei5Var5.setPadding(hm.L(7.33f), 0, hm.L(7.33f), 0);
                                                    zv1Var2.Y0.l(zv1Var2.L);
                                                    zv1Var2.Y0.q(false);
                                                    zv1Var2.Y0.u(nd6.M0(2131750178, null));
                                                    zv1Var2.Y0.o(1.0f, (-width2) + 7.33f);
                                                    zv1Var2.m1.addView(zv1Var2.Y0, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ei5 ei5Var6 = zv1Var2.Y0;
                                                    ei5Var6.r0 = new hn1(zv1Var2, (byte) 10);
                                                    ei5Var6.w();
                                                    gi5.h.b();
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
                            if (zv1Var.a1 == null && !z && gi5.f.c()) {
                                hm.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        bw1 bw1Var2 = bw1Var;
                                        zv1 zv1Var2 = zv1Var;
                                        switch (b2) {
                                            case 0:
                                                if (zv1Var2.getParentActivity() != null) {
                                                    float f2 = zv1Var2.w.f(2).d / hm.p;
                                                    float width = ((bw1Var2.getWidth() / 2.0f) + (zv1Var2.m1.getWidth() - (bw1Var2.getX() + bw1Var2.getWidth()))) / hm.p;
                                                    ei5 ei5Var2 = new ei5(zv1Var2.getParentActivity(), 3);
                                                    zv1Var2.a1 = ei5Var2;
                                                    ei5Var2.setPadding(hm.L(7.33f), 0, hm.L(7.33f), 0);
                                                    zv1Var2.a1.l(zv1Var2.L);
                                                    zv1Var2.a1.q(false);
                                                    ei5 ei5Var3 = zv1Var2.a1;
                                                    String M0 = nd6.M0(2131744045, null);
                                                    if (ei5Var3.getMeasuredWidth() < 0) {
                                                        ei5Var3.H = M0;
                                                    } else {
                                                        ei5Var3.I.t(M0, !nd6.a0, true);
                                                    }
                                                    zv1Var2.a1.o(1.0f, (-width) + 7.33f);
                                                    zv1Var2.m1.addView(zv1Var2.a1, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ei5 ei5Var4 = zv1Var2.a1;
                                                    ei5Var4.r0 = new hn1(zv1Var2, (byte) 26);
                                                    ei5Var4.w();
                                                    gi5.f.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (zv1Var2.getParentActivity() != null) {
                                                    float f3 = zv1Var2.w.f(2).d / hm.p;
                                                    float width2 = ((bw1Var2.getWidth() / 2.0f) + (zv1Var2.m1.getWidth() - (bw1Var2.getX() + bw1Var2.getWidth()))) / hm.p;
                                                    ei5 ei5Var5 = new ei5(zv1Var2.getParentActivity(), 3);
                                                    zv1Var2.Y0 = ei5Var5;
                                                    ei5Var5.setPadding(hm.L(7.33f), 0, hm.L(7.33f), 0);
                                                    zv1Var2.Y0.l(zv1Var2.L);
                                                    zv1Var2.Y0.q(false);
                                                    zv1Var2.Y0.u(nd6.M0(2131750178, null));
                                                    zv1Var2.Y0.o(1.0f, (-width2) + 7.33f);
                                                    zv1Var2.m1.addView(zv1Var2.Y0, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ei5 ei5Var6 = zv1Var2.Y0;
                                                    ei5Var6.r0 = new hn1(zv1Var2, (byte) 10);
                                                    ei5Var6.w();
                                                    gi5.h.b();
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
                ryVar.b = true;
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
        ry[] ryVarArr = this.a;
        for (ry ryVar : ryVarArr) {
            if (ryVar != null) {
                bw1 bw1Var = (bw1) ryVar.c;
                float f2 = ((fn0) ryVar.d).e * this.E;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                bw1Var.setVisibility(i);
                bw1Var.setAlpha(f2);
                bw1Var.setScaleX(hm.R1(0.4f, 1.0f, f2));
                bw1Var.setScaleY(hm.R1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = K;
        ry ryVar2 = ryVarArr[iArr2[0]];
        if (ryVar2 != null) {
            float L2 = ((fn0) ryVar2.d).e * hm.L(54.0f);
            ((bw1) ryVar2.c).setTranslationX(hm.L(1.0f) + this.F);
            this.F += L2;
        }
        int i2 = 0;
        while (true) {
            iArr = L;
            if (i2 >= 4) {
                break;
            }
            ry ryVar3 = ryVarArr[iArr[i2]];
            if (ryVar3 != null) {
                bw1 bw1Var2 = (bw1) ryVar3.c;
                float L3 = ((fn0) ryVar3.d).e * hm.L(54.0f);
                bw1Var2.setTranslationX(((getMeasuredWidth() - bw1Var2.getMeasuredWidth()) - hm.L(1.0f)) - this.G);
                this.G += L3;
            }
            i2++;
        }
        if (this.E < 1.0f) {
            ry ryVar4 = ryVarArr[iArr2[0]];
            if (ryVar4 != null) {
                bw1 bw1Var3 = (bw1) ryVar4.c;
                bw1Var3.setTranslationX(bw1Var3.getTranslationX() - ((1.0f - this.E) * this.F));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                ry ryVar5 = ryVarArr[iArr[i3]];
                if (ryVar5 != null) {
                    bw1 bw1Var4 = (bw1) ryVar5.c;
                    bw1Var4.setTranslationX(((1.0f - this.E) * this.G) + bw1Var4.getTranslationX());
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
            this.F = hm.R1(this.F, measuredWidth - hm.L(3.33f), f5);
            this.G = hm.R1(this.G, (getMeasuredWidth() - f) - hm.L(17.66f), f5);
        }
        ew1 ew1Var = this.d;
        if (ew1Var != null) {
            float f6 = this.F;
            float f7 = this.G;
            db2 db2Var = ((em1) ew1Var).b.U;
            db2Var.G = f6;
            db2Var.H = f7;
            db2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int i;
        int i2;
        int L2 = hm.L(7.0f);
        int L3 = hm.L(7.0f);
        int i3 = K[0];
        ry[] ryVarArr = this.a;
        ry ryVar = ryVarArr[i3];
        if (ryVar != null) {
            if (((fn0) ryVar.d).f) {
                i2 = hm.L(54.0f);
            } else {
                i2 = 0;
            }
            L2 += i2;
        }
        for (int i4 = 0; i4 < 4; i4++) {
            ry ryVar2 = ryVarArr[L[i4]];
            if (ryVar2 != null) {
                if (((fn0) ryVar2.d).f) {
                    i = hm.L(54.0f);
                } else {
                    i = 0;
                }
                L3 += i;
            }
        }
        FrameLayout frameLayout = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
        if (marginLayoutParams.leftMargin != L2 || marginLayoutParams.rightMargin != L3) {
            marginLayoutParams.leftMargin = L2;
            marginLayoutParams.rightMargin = L3;
            if (z) {
                frameLayout.requestLayout();
            }
        }
    }

    public final void c(int i, boolean z, boolean z2) {
        if (i >= 0) {
            ry[] ryVarArr = this.a;
            if (i < ryVarArr.length) {
                if (ryVarArr[i] == null) {
                    if (z) {
                        fn0 fn0Var = new fn0((i << 16) | 1, this, r53.h, 300L, false);
                        bw1 d = bw1.d(getContext(), this.n, this.r, this.h, J[i], 48);
                        if (i == 1) {
                            d.setContentDescription(nd6.M0(2131746432, null));
                        } else if (i == 2) {
                            d.setContentDescription(nd6.M0(2131752275, null));
                        } else if (i == 0) {
                            d.setContentDescription(nd6.M0(2131745532, null));
                        } else if (i == 3) {
                            d.setContentDescription(nd6.M0(2131752829, null));
                        }
                        s1f.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new ib(this, i, (byte) 1));
                        addView(d, dve.c(56.0f, 56));
                        ryVarArr[i] = new ry(d, fn0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((fn0) ryVarArr[i].d).a(z, z2);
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
            float measuredWidth = (getMeasuredWidth() - hm.L(10.0f)) - this.G;
            float measuredHeight = getMeasuredHeight() - hm.L(9.0f);
            RectF rectF = M;
            rectF.set(this.F + hm.L(10.0f), hm.L(9.0f), measuredWidth, measuredHeight);
            int i2 = this.I;
            Paint paint = this.H;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, hm.L(19.0f), hm.L(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = M;
            rectF.set(this.F + hm.L(1.0f), 0.0f, (getMeasuredWidth() - hm.L(1.0f)) - this.G, getMeasuredHeight());
            Rect rect = hm.Q;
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

    public void setOnButtonsTotalWidthChanged(ew1 ew1Var) {
        this.d = ew1Var;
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
        ry[] ryVarArr;
        for (ry ryVar : this.a) {
            if (ryVar != null) {
                ((bw1) ryVar.c).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
