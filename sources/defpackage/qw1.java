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
public class qw1 extends FrameLayout implements ab4, fwb {
    public static final int[] J = {2131232364, 2131231510, 2131231512, 2131232192, 2131232192};
    public static final int[] K = {0};
    public static final int[] L = {1, 2, 3, 4};
    public static final RectF M = new RectF();
    public float E;
    public float F;
    public float G;
    public final Paint H;
    public int I;
    public final oy[] a;
    public final View.OnClickListener[] b;
    public final sm1[] c;
    public pw1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final iwb h;
    public final sm0 n;
    public final im0 r;
    public boolean s;
    public qm0 w;
    public final nn0 x;
    public final nn0 y;

    public qw1(Context context, iwb iwbVar, im0 im0Var, sm0 sm0Var) {
        super(context);
        this.a = new oy[5];
        this.b = new View.OnClickListener[5];
        this.c = new sm1[5];
        this.f = new HashSet();
        t63 t63Var = t63.h;
        this.x = new nn0(99, this, t63Var, 320L, false);
        this.y = new nn0(100, this, t63Var, 320L, false);
        this.H = new Paint(1);
        this.I = 0;
        this.n = sm0Var;
        this.r = im0Var;
        this.h = iwbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        sj sjVar = qqc.a;
        frameLayout.setOutlineProvider(new oqc(0, bm.M(22.0f)));
        addView(frameLayout, k1f.e(-1, 44, 16));
    }

    @Override
    public final void D(float f, int i) {
        oy oyVar;
        yl5 yl5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            oy[] oyVarArr = this.a;
            if (i2 < oyVarArr.length && (oyVar = oyVarArr[i2]) != null && i3 == 1 && ((nn0) oyVar.d).f) {
                sm1 sm1Var = this.c[i2];
                if (sm1Var != null) {
                    final mw1 mw1Var = (mw1) oyVar.c;
                    boolean z = oyVar.b;
                    byte b = sm1Var.a;
                    final kw1 kw1Var = sm1Var.b;
                    switch (b) {
                        case 26:
                            if (kw1Var.Y0 == null && !z && (((yl5Var = kw1Var.a1) == null || !yl5Var.W) && am5.h.c())) {
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        mw1 mw1Var2 = mw1Var;
                                        kw1 kw1Var2 = kw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (kw1Var2.getParentActivity() != null) {
                                                    float f2 = kw1Var2.w.f(2).d / bm.p;
                                                    float width = ((mw1Var2.getWidth() / 2.0f) + (kw1Var2.m1.getWidth() - (mw1Var2.getX() + mw1Var2.getWidth()))) / bm.p;
                                                    yl5 yl5Var2 = new yl5(kw1Var2.getParentActivity(), 3);
                                                    kw1Var2.Y0 = yl5Var2;
                                                    yl5Var2.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    kw1Var2.Y0.l(kw1Var2.L);
                                                    kw1Var2.Y0.q(false);
                                                    kw1Var2.Y0.u(kh6.M0(2131750203, null));
                                                    kw1Var2.Y0.o(1.0f, (-width) + 7.33f);
                                                    kw1Var2.m1.addView(kw1Var2.Y0, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    yl5 yl5Var3 = kw1Var2.Y0;
                                                    yl5Var3.r0 = new sn1(kw1Var2, (byte) 19);
                                                    yl5Var3.w();
                                                    am5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (kw1Var2.getParentActivity() != null) {
                                                    float f3 = kw1Var2.w.f(2).d / bm.p;
                                                    float width2 = ((mw1Var2.getWidth() / 2.0f) + (kw1Var2.m1.getWidth() - (mw1Var2.getX() + mw1Var2.getWidth()))) / bm.p;
                                                    yl5 yl5Var4 = new yl5(kw1Var2.getParentActivity(), 3);
                                                    kw1Var2.a1 = yl5Var4;
                                                    yl5Var4.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    kw1Var2.a1.l(kw1Var2.L);
                                                    kw1Var2.a1.q(false);
                                                    yl5 yl5Var5 = kw1Var2.a1;
                                                    String M0 = kh6.M0(2131744010, null);
                                                    if (yl5Var5.getMeasuredWidth() < 0) {
                                                        yl5Var5.H = M0;
                                                    } else {
                                                        yl5Var5.I.t(M0, !kh6.a0, true);
                                                    }
                                                    kw1Var2.a1.o(1.0f, (-width2) + 7.33f);
                                                    kw1Var2.m1.addView(kw1Var2.a1, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    yl5 yl5Var6 = kw1Var2.a1;
                                                    yl5Var6.r0 = new sn1(kw1Var2, (byte) 28);
                                                    yl5Var6.w();
                                                    am5.f.b();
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
                            if (kw1Var.a1 == null && !z && am5.f.c()) {
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        mw1 mw1Var2 = mw1Var;
                                        kw1 kw1Var2 = kw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (kw1Var2.getParentActivity() != null) {
                                                    float f2 = kw1Var2.w.f(2).d / bm.p;
                                                    float width = ((mw1Var2.getWidth() / 2.0f) + (kw1Var2.m1.getWidth() - (mw1Var2.getX() + mw1Var2.getWidth()))) / bm.p;
                                                    yl5 yl5Var2 = new yl5(kw1Var2.getParentActivity(), 3);
                                                    kw1Var2.Y0 = yl5Var2;
                                                    yl5Var2.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    kw1Var2.Y0.l(kw1Var2.L);
                                                    kw1Var2.Y0.q(false);
                                                    kw1Var2.Y0.u(kh6.M0(2131750203, null));
                                                    kw1Var2.Y0.o(1.0f, (-width) + 7.33f);
                                                    kw1Var2.m1.addView(kw1Var2.Y0, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    yl5 yl5Var3 = kw1Var2.Y0;
                                                    yl5Var3.r0 = new sn1(kw1Var2, (byte) 19);
                                                    yl5Var3.w();
                                                    am5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (kw1Var2.getParentActivity() != null) {
                                                    float f3 = kw1Var2.w.f(2).d / bm.p;
                                                    float width2 = ((mw1Var2.getWidth() / 2.0f) + (kw1Var2.m1.getWidth() - (mw1Var2.getX() + mw1Var2.getWidth()))) / bm.p;
                                                    yl5 yl5Var4 = new yl5(kw1Var2.getParentActivity(), 3);
                                                    kw1Var2.a1 = yl5Var4;
                                                    yl5Var4.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    kw1Var2.a1.l(kw1Var2.L);
                                                    kw1Var2.a1.q(false);
                                                    yl5 yl5Var5 = kw1Var2.a1;
                                                    String M0 = kh6.M0(2131744010, null);
                                                    if (yl5Var5.getMeasuredWidth() < 0) {
                                                        yl5Var5.H = M0;
                                                    } else {
                                                        yl5Var5.I.t(M0, !kh6.a0, true);
                                                    }
                                                    kw1Var2.a1.o(1.0f, (-width2) + 7.33f);
                                                    kw1Var2.m1.addView(kw1Var2.a1, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    yl5 yl5Var6 = kw1Var2.a1;
                                                    yl5Var6.r0 = new sn1(kw1Var2, (byte) 28);
                                                    yl5Var6.w();
                                                    am5.f.b();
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
                oyVar.b = true;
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
        oy[] oyVarArr = this.a;
        for (oy oyVar : oyVarArr) {
            if (oyVar != null) {
                mw1 mw1Var = (mw1) oyVar.c;
                float f2 = ((nn0) oyVar.d).e * this.E;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                mw1Var.setVisibility(i);
                mw1Var.setAlpha(f2);
                mw1Var.setScaleX(bm.U1(0.4f, 1.0f, f2));
                mw1Var.setScaleY(bm.U1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = K;
        oy oyVar2 = oyVarArr[iArr2[0]];
        if (oyVar2 != null) {
            float M2 = ((nn0) oyVar2.d).e * bm.M(54.0f);
            ((mw1) oyVar2.c).setTranslationX(bm.M(1.0f) + this.F);
            this.F += M2;
        }
        int i2 = 0;
        while (true) {
            iArr = L;
            if (i2 >= 4) {
                break;
            }
            oy oyVar3 = oyVarArr[iArr[i2]];
            if (oyVar3 != null) {
                mw1 mw1Var2 = (mw1) oyVar3.c;
                float M3 = ((nn0) oyVar3.d).e * bm.M(54.0f);
                mw1Var2.setTranslationX(((getMeasuredWidth() - mw1Var2.getMeasuredWidth()) - bm.M(1.0f)) - this.G);
                this.G += M3;
            }
            i2++;
        }
        if (this.E < 1.0f) {
            oy oyVar4 = oyVarArr[iArr2[0]];
            if (oyVar4 != null) {
                mw1 mw1Var3 = (mw1) oyVar4.c;
                mw1Var3.setTranslationX(mw1Var3.getTranslationX() - ((1.0f - this.E) * this.F));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                oy oyVar5 = oyVarArr[iArr[i3]];
                if (oyVar5 != null) {
                    mw1 mw1Var4 = (mw1) oyVar5.c;
                    mw1Var4.setTranslationX(((1.0f - this.E) * this.G) + mw1Var4.getTranslationX());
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
            this.F = bm.U1(this.F, measuredWidth - bm.M(3.33f), f5);
            this.G = bm.U1(this.G, (getMeasuredWidth() - f) - bm.M(17.66f), f5);
        }
        pw1 pw1Var = this.d;
        if (pw1Var != null) {
            float f6 = this.F;
            float f7 = this.G;
            yb2 yb2Var = ((sm1) pw1Var).b.U;
            yb2Var.G = f6;
            yb2Var.H = f7;
            yb2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = bm.M(7.0f);
        int M3 = bm.M(7.0f);
        int i = K[0];
        oy[] oyVarArr = this.a;
        oy oyVar = oyVarArr[i];
        if (oyVar != null) {
            M2 += Math.round(((nn0) oyVar.d).e * bm.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            oy oyVar2 = oyVarArr[L[i2]];
            if (oyVar2 != null) {
                M3 = Math.round(((nn0) oyVar2.d).e * bm.M(54.0f)) + M3;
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
            oy[] oyVarArr = this.a;
            if (i < oyVarArr.length) {
                if (oyVarArr[i] == null) {
                    if (z) {
                        nn0 nn0Var = new nn0((i << 16) | 1, this, t63.h, 300L, false);
                        mw1 d = mw1.d(getContext(), this.n, this.r, this.h, J[i], 48);
                        if (i == 1) {
                            d.setContentDescription(kh6.M0(2131746403, null));
                        } else if (i == 2) {
                            d.setContentDescription(kh6.M0(2131752300, null));
                        } else if (i == 0) {
                            d.setContentDescription(kh6.M0(2131745500, null));
                        } else if (i == 3) {
                            d.setContentDescription(kh6.M0(2131752854, null));
                        }
                        w7f.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new lb(this, i, (byte) 1));
                        addView(d, k1f.c(56.0f, 56));
                        oyVarArr[i] = new oy(d, nn0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((nn0) oyVarArr[i].d).a(z, z2);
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
            float measuredWidth = (getMeasuredWidth() - bm.M(10.0f)) - this.G;
            float measuredHeight = getMeasuredHeight() - bm.M(9.0f);
            RectF rectF = M;
            rectF.set(this.F + bm.M(10.0f), bm.M(9.0f), measuredWidth, measuredHeight);
            int i2 = this.I;
            Paint paint = this.H;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, bm.M(19.0f), bm.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = M;
            rectF.set(this.F + bm.M(1.0f), 0.0f, (getMeasuredWidth() - bm.M(1.0f)) - this.G, getMeasuredHeight());
            Rect rect = bm.Q;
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

    public void setOnButtonsTotalWidthChanged(pw1 pw1Var) {
        this.d = pw1Var;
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
    public final void t(int i, float f, float f2, bb4 bb4Var) {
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
            oy[] oyVarArr = this.a;
            if (i2 < oyVarArr.length && oyVarArr[i2] != null && i3 == 1) {
                b(true);
                a();
                invalidate();
            }
        }
    }

    @Override
    public final void updateColors() {
        oy[] oyVarArr;
        for (oy oyVar : this.a) {
            if (oyVar != null) {
                ((mw1) oyVar.c).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
