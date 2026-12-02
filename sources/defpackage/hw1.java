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
public class hw1 extends FrameLayout implements ta4, ptb {
    public static final int[] J = {2131232362, 2131231510, 2131231512, 2131232190, 2131232190};
    public static final int[] K = {0};
    public static final int[] L = {1, 2, 3, 4};
    public static final RectF M = new RectF();
    public float E;
    public float F;
    public float G;
    public final Paint H;
    public int I;
    public final dy[] a;
    public final View.OnClickListener[] b;
    public final fm1[] c;
    public gw1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final stb h;
    public final im0 n;
    public final yl0 r;
    public boolean s;
    public gm0 w;
    public final cn0 x;
    public final cn0 y;

    public hw1(Context context, stb stbVar, yl0 yl0Var, im0 im0Var) {
        super(context);
        this.a = new dy[5];
        this.b = new View.OnClickListener[5];
        this.c = new fm1[5];
        this.f = new HashSet();
        j63 j63Var = j63.h;
        this.x = new cn0(99, this, j63Var, 320L, false);
        this.y = new cn0(100, this, j63Var, 320L, false);
        this.H = new Paint(1);
        this.I = 0;
        this.n = im0Var;
        this.r = yl0Var;
        this.h = stbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        fj fjVar = aoc.a;
        frameLayout.setOutlineProvider(new ync(0, ol.M(22.0f)));
        addView(frameLayout, tye.e(-1, 44, 16));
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
            dy[] dyVarArr = this.a;
            if (i2 < dyVarArr.length && dyVarArr[i2] != null && i3 == 1) {
                b(true);
                a();
                invalidate();
            }
        }
    }

    @Override
    public final void G(float f, int i) {
        dy dyVar;
        fk5 fk5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            dy[] dyVarArr = this.a;
            if (i2 < dyVarArr.length && (dyVar = dyVarArr[i2]) != null && i3 == 1 && ((cn0) dyVar.d).f) {
                fm1 fm1Var = this.c[i2];
                if (fm1Var != null) {
                    final dw1 dw1Var = (dw1) dyVar.c;
                    boolean z = dyVar.b;
                    byte b = fm1Var.a;
                    final bw1 bw1Var = fm1Var.b;
                    switch (b) {
                        case 26:
                            if (bw1Var.Y0 == null && !z && (((fk5Var = bw1Var.a1) == null || !fk5Var.W) && hk5.h.c())) {
                                ol.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        dw1 dw1Var2 = dw1Var;
                                        bw1 bw1Var2 = bw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (bw1Var2.getParentActivity() != null) {
                                                    float f2 = bw1Var2.w.f(2).d / ol.p;
                                                    float width = ((dw1Var2.getWidth() / 2.0f) + (bw1Var2.m1.getWidth() - (dw1Var2.getX() + dw1Var2.getWidth()))) / ol.p;
                                                    fk5 fk5Var2 = new fk5(bw1Var2.getParentActivity(), 3);
                                                    bw1Var2.a1 = fk5Var2;
                                                    fk5Var2.setPadding(ol.M(7.33f), 0, ol.M(7.33f), 0);
                                                    bw1Var2.a1.l(bw1Var2.L);
                                                    bw1Var2.a1.q(false);
                                                    fk5 fk5Var3 = bw1Var2.a1;
                                                    String M0 = pf6.M0(2131744063, null);
                                                    if (fk5Var3.getMeasuredWidth() < 0) {
                                                        fk5Var3.H = M0;
                                                    } else {
                                                        fk5Var3.I.t(M0, !pf6.a0, true);
                                                    }
                                                    bw1Var2.a1.o(1.0f, (-width) + 7.33f);
                                                    bw1Var2.m1.addView(bw1Var2.a1, tye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    fk5 fk5Var4 = bw1Var2.a1;
                                                    fk5Var4.r0 = new in1(bw1Var2, (byte) 26);
                                                    fk5Var4.w();
                                                    hk5.f.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (bw1Var2.getParentActivity() != null) {
                                                    float f3 = bw1Var2.w.f(2).d / ol.p;
                                                    float width2 = ((dw1Var2.getWidth() / 2.0f) + (bw1Var2.m1.getWidth() - (dw1Var2.getX() + dw1Var2.getWidth()))) / ol.p;
                                                    fk5 fk5Var5 = new fk5(bw1Var2.getParentActivity(), 3);
                                                    bw1Var2.Y0 = fk5Var5;
                                                    fk5Var5.setPadding(ol.M(7.33f), 0, ol.M(7.33f), 0);
                                                    bw1Var2.Y0.l(bw1Var2.L);
                                                    bw1Var2.Y0.q(false);
                                                    bw1Var2.Y0.u(pf6.M0(2131750202, null));
                                                    bw1Var2.Y0.o(1.0f, (-width2) + 7.33f);
                                                    bw1Var2.m1.addView(bw1Var2.Y0, tye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    fk5 fk5Var6 = bw1Var2.Y0;
                                                    fk5Var6.r0 = new in1(bw1Var2, (byte) 10);
                                                    fk5Var6.w();
                                                    hk5.h.b();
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
                            if (bw1Var.a1 == null && !z && hk5.f.c()) {
                                ol.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        dw1 dw1Var2 = dw1Var;
                                        bw1 bw1Var2 = bw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (bw1Var2.getParentActivity() != null) {
                                                    float f2 = bw1Var2.w.f(2).d / ol.p;
                                                    float width = ((dw1Var2.getWidth() / 2.0f) + (bw1Var2.m1.getWidth() - (dw1Var2.getX() + dw1Var2.getWidth()))) / ol.p;
                                                    fk5 fk5Var2 = new fk5(bw1Var2.getParentActivity(), 3);
                                                    bw1Var2.a1 = fk5Var2;
                                                    fk5Var2.setPadding(ol.M(7.33f), 0, ol.M(7.33f), 0);
                                                    bw1Var2.a1.l(bw1Var2.L);
                                                    bw1Var2.a1.q(false);
                                                    fk5 fk5Var3 = bw1Var2.a1;
                                                    String M0 = pf6.M0(2131744063, null);
                                                    if (fk5Var3.getMeasuredWidth() < 0) {
                                                        fk5Var3.H = M0;
                                                    } else {
                                                        fk5Var3.I.t(M0, !pf6.a0, true);
                                                    }
                                                    bw1Var2.a1.o(1.0f, (-width) + 7.33f);
                                                    bw1Var2.m1.addView(bw1Var2.a1, tye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    fk5 fk5Var4 = bw1Var2.a1;
                                                    fk5Var4.r0 = new in1(bw1Var2, (byte) 26);
                                                    fk5Var4.w();
                                                    hk5.f.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (bw1Var2.getParentActivity() != null) {
                                                    float f3 = bw1Var2.w.f(2).d / ol.p;
                                                    float width2 = ((dw1Var2.getWidth() / 2.0f) + (bw1Var2.m1.getWidth() - (dw1Var2.getX() + dw1Var2.getWidth()))) / ol.p;
                                                    fk5 fk5Var5 = new fk5(bw1Var2.getParentActivity(), 3);
                                                    bw1Var2.Y0 = fk5Var5;
                                                    fk5Var5.setPadding(ol.M(7.33f), 0, ol.M(7.33f), 0);
                                                    bw1Var2.Y0.l(bw1Var2.L);
                                                    bw1Var2.Y0.q(false);
                                                    bw1Var2.Y0.u(pf6.M0(2131750202, null));
                                                    bw1Var2.Y0.o(1.0f, (-width2) + 7.33f);
                                                    bw1Var2.m1.addView(bw1Var2.Y0, tye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    fk5 fk5Var6 = bw1Var2.Y0;
                                                    fk5Var6.r0 = new in1(bw1Var2, (byte) 10);
                                                    fk5Var6.w();
                                                    hk5.h.b();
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
                dyVar.b = true;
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
        dy[] dyVarArr = this.a;
        for (dy dyVar : dyVarArr) {
            if (dyVar != null) {
                dw1 dw1Var = (dw1) dyVar.c;
                float f2 = ((cn0) dyVar.d).e * this.E;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                dw1Var.setVisibility(i);
                dw1Var.setAlpha(f2);
                dw1Var.setScaleX(ol.S1(0.4f, 1.0f, f2));
                dw1Var.setScaleY(ol.S1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = K;
        dy dyVar2 = dyVarArr[iArr2[0]];
        if (dyVar2 != null) {
            float M2 = ((cn0) dyVar2.d).e * ol.M(54.0f);
            ((dw1) dyVar2.c).setTranslationX(ol.M(1.0f) + this.F);
            this.F += M2;
        }
        int i2 = 0;
        while (true) {
            iArr = L;
            if (i2 >= 4) {
                break;
            }
            dy dyVar3 = dyVarArr[iArr[i2]];
            if (dyVar3 != null) {
                dw1 dw1Var2 = (dw1) dyVar3.c;
                float M3 = ((cn0) dyVar3.d).e * ol.M(54.0f);
                dw1Var2.setTranslationX(((getMeasuredWidth() - dw1Var2.getMeasuredWidth()) - ol.M(1.0f)) - this.G);
                this.G += M3;
            }
            i2++;
        }
        if (this.E < 1.0f) {
            dy dyVar4 = dyVarArr[iArr2[0]];
            if (dyVar4 != null) {
                dw1 dw1Var3 = (dw1) dyVar4.c;
                dw1Var3.setTranslationX(dw1Var3.getTranslationX() - ((1.0f - this.E) * this.F));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                dy dyVar5 = dyVarArr[iArr[i3]];
                if (dyVar5 != null) {
                    dw1 dw1Var4 = (dw1) dyVar5.c;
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
            this.F = ol.S1(this.F, measuredWidth - ol.M(3.33f), f5);
            this.G = ol.S1(this.G, (getMeasuredWidth() - f) - ol.M(17.66f), f5);
        }
        gw1 gw1Var = this.d;
        if (gw1Var != null) {
            float f6 = this.F;
            float f7 = this.G;
            ob2 ob2Var = ((fm1) gw1Var).b.U;
            ob2Var.G = f6;
            ob2Var.H = f7;
            ob2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int i;
        int i2;
        int M2 = ol.M(7.0f);
        int M3 = ol.M(7.0f);
        int i3 = K[0];
        dy[] dyVarArr = this.a;
        dy dyVar = dyVarArr[i3];
        if (dyVar != null) {
            if (((cn0) dyVar.d).f) {
                i2 = ol.M(54.0f);
            } else {
                i2 = 0;
            }
            M2 += i2;
        }
        for (int i4 = 0; i4 < 4; i4++) {
            dy dyVar2 = dyVarArr[L[i4]];
            if (dyVar2 != null) {
                if (((cn0) dyVar2.d).f) {
                    i = ol.M(54.0f);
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
            dy[] dyVarArr = this.a;
            if (i < dyVarArr.length) {
                if (dyVarArr[i] == null) {
                    if (z) {
                        cn0 cn0Var = new cn0((i << 16) | 1, this, j63.h, 300L, false);
                        dw1 d = dw1.d(getContext(), this.n, this.r, this.h, J[i], 48);
                        if (i == 1) {
                            d.setContentDescription(pf6.M0(2131746451, null));
                        } else if (i == 2) {
                            d.setContentDescription(pf6.M0(2131752299, null));
                        } else if (i == 0) {
                            d.setContentDescription(pf6.M0(2131745551, null));
                        } else if (i == 3) {
                            d.setContentDescription(pf6.M0(2131752853, null));
                        }
                        e5f.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new ib(this, i, (byte) 1));
                        addView(d, tye.c(56.0f, 56));
                        dyVarArr[i] = new dy(d, cn0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((cn0) dyVarArr[i].d).a(z, z2);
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
            float measuredWidth = (getMeasuredWidth() - ol.M(10.0f)) - this.G;
            float measuredHeight = getMeasuredHeight() - ol.M(9.0f);
            RectF rectF = M;
            rectF.set(this.F + ol.M(10.0f), ol.M(9.0f), measuredWidth, measuredHeight);
            int i2 = this.I;
            Paint paint = this.H;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, ol.M(19.0f), ol.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = M;
            rectF.set(this.F + ol.M(1.0f), 0.0f, (getMeasuredWidth() - ol.M(1.0f)) - this.G, getMeasuredHeight());
            Rect rect = ol.Q;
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
        dy[] dyVarArr;
        for (dy dyVar : this.a) {
            if (dyVar != null) {
                ((dw1) dyVar.c).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
