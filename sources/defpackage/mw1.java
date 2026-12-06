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
public class mw1 extends FrameLayout implements wa4, kvb {
    public static final int[] J = {2131232362, 2131231510, 2131231512, 2131232190, 2131232190};
    public static final int[] K = {0};
    public static final int[] L = {1, 2, 3, 4};
    public static final RectF M = new RectF();
    public float E;
    public float F;
    public float G;
    public final Paint H;
    public int I;
    public final jy[] a;
    public final View.OnClickListener[] b;
    public final nm1[] c;
    public lw1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final nvb h;
    public final nm0 n;
    public final dm0 r;
    public boolean s;
    public lm0 w;
    public final in0 x;
    public final in0 y;

    public mw1(Context context, nvb nvbVar, dm0 dm0Var, nm0 nm0Var) {
        super(context);
        this.a = new jy[5];
        this.b = new View.OnClickListener[5];
        this.c = new nm1[5];
        this.f = new HashSet();
        n63 n63Var = n63.h;
        this.x = new in0(99, this, n63Var, 320L, false);
        this.y = new in0(100, this, n63Var, 320L, false);
        this.H = new Paint(1);
        this.I = 0;
        this.n = nm0Var;
        this.r = dm0Var;
        this.h = nvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        mj mjVar = wpc.a;
        frameLayout.setOutlineProvider(new upc(0, ul.M(22.0f)));
        addView(frameLayout, n0f.e(-1, 44, 16));
    }

    @Override
    public final void J(float f, int i) {
        jy jyVar;
        uk5 uk5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            jy[] jyVarArr = this.a;
            if (i2 < jyVarArr.length && (jyVar = jyVarArr[i2]) != null && i3 == 1 && ((in0) jyVar.d).f) {
                nm1 nm1Var = this.c[i2];
                if (nm1Var != null) {
                    final iw1 iw1Var = (iw1) jyVar.c;
                    boolean z = jyVar.b;
                    byte b = nm1Var.a;
                    final gw1 gw1Var = nm1Var.b;
                    switch (b) {
                        case 26:
                            if (gw1Var.Y0 == null && !z && (((uk5Var = gw1Var.a1) == null || !uk5Var.W) && wk5.h.c())) {
                                ul.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        iw1 iw1Var2 = iw1Var;
                                        gw1 gw1Var2 = gw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (gw1Var2.getParentActivity() != null) {
                                                    float f2 = gw1Var2.w.f(2).d / ul.p;
                                                    float width = ((iw1Var2.getWidth() / 2.0f) + (gw1Var2.m1.getWidth() - (iw1Var2.getX() + iw1Var2.getWidth()))) / ul.p;
                                                    uk5 uk5Var2 = new uk5(gw1Var2.getParentActivity(), 3);
                                                    gw1Var2.Y0 = uk5Var2;
                                                    uk5Var2.setPadding(ul.M(7.33f), 0, ul.M(7.33f), 0);
                                                    gw1Var2.Y0.l(gw1Var2.L);
                                                    gw1Var2.Y0.q(false);
                                                    gw1Var2.Y0.u(fg6.M0(2131750203, null));
                                                    gw1Var2.Y0.o(1.0f, (-width) + 7.33f);
                                                    gw1Var2.m1.addView(gw1Var2.Y0, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    uk5 uk5Var3 = gw1Var2.Y0;
                                                    uk5Var3.r0 = new nn1(gw1Var2, (byte) 19);
                                                    uk5Var3.w();
                                                    wk5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (gw1Var2.getParentActivity() != null) {
                                                    float f3 = gw1Var2.w.f(2).d / ul.p;
                                                    float width2 = ((iw1Var2.getWidth() / 2.0f) + (gw1Var2.m1.getWidth() - (iw1Var2.getX() + iw1Var2.getWidth()))) / ul.p;
                                                    uk5 uk5Var4 = new uk5(gw1Var2.getParentActivity(), 3);
                                                    gw1Var2.a1 = uk5Var4;
                                                    uk5Var4.setPadding(ul.M(7.33f), 0, ul.M(7.33f), 0);
                                                    gw1Var2.a1.l(gw1Var2.L);
                                                    gw1Var2.a1.q(false);
                                                    uk5 uk5Var5 = gw1Var2.a1;
                                                    String M0 = fg6.M0(2131744019, null);
                                                    if (uk5Var5.getMeasuredWidth() < 0) {
                                                        uk5Var5.H = M0;
                                                    } else {
                                                        uk5Var5.I.t(M0, !fg6.a0, true);
                                                    }
                                                    gw1Var2.a1.o(1.0f, (-width2) + 7.33f);
                                                    gw1Var2.m1.addView(gw1Var2.a1, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    uk5 uk5Var6 = gw1Var2.a1;
                                                    uk5Var6.r0 = new nn1(gw1Var2, (byte) 28);
                                                    uk5Var6.w();
                                                    wk5.f.b();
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
                            if (gw1Var.a1 == null && !z && wk5.f.c()) {
                                ul.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        iw1 iw1Var2 = iw1Var;
                                        gw1 gw1Var2 = gw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (gw1Var2.getParentActivity() != null) {
                                                    float f2 = gw1Var2.w.f(2).d / ul.p;
                                                    float width = ((iw1Var2.getWidth() / 2.0f) + (gw1Var2.m1.getWidth() - (iw1Var2.getX() + iw1Var2.getWidth()))) / ul.p;
                                                    uk5 uk5Var2 = new uk5(gw1Var2.getParentActivity(), 3);
                                                    gw1Var2.Y0 = uk5Var2;
                                                    uk5Var2.setPadding(ul.M(7.33f), 0, ul.M(7.33f), 0);
                                                    gw1Var2.Y0.l(gw1Var2.L);
                                                    gw1Var2.Y0.q(false);
                                                    gw1Var2.Y0.u(fg6.M0(2131750203, null));
                                                    gw1Var2.Y0.o(1.0f, (-width) + 7.33f);
                                                    gw1Var2.m1.addView(gw1Var2.Y0, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    uk5 uk5Var3 = gw1Var2.Y0;
                                                    uk5Var3.r0 = new nn1(gw1Var2, (byte) 19);
                                                    uk5Var3.w();
                                                    wk5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (gw1Var2.getParentActivity() != null) {
                                                    float f3 = gw1Var2.w.f(2).d / ul.p;
                                                    float width2 = ((iw1Var2.getWidth() / 2.0f) + (gw1Var2.m1.getWidth() - (iw1Var2.getX() + iw1Var2.getWidth()))) / ul.p;
                                                    uk5 uk5Var4 = new uk5(gw1Var2.getParentActivity(), 3);
                                                    gw1Var2.a1 = uk5Var4;
                                                    uk5Var4.setPadding(ul.M(7.33f), 0, ul.M(7.33f), 0);
                                                    gw1Var2.a1.l(gw1Var2.L);
                                                    gw1Var2.a1.q(false);
                                                    uk5 uk5Var5 = gw1Var2.a1;
                                                    String M0 = fg6.M0(2131744019, null);
                                                    if (uk5Var5.getMeasuredWidth() < 0) {
                                                        uk5Var5.H = M0;
                                                    } else {
                                                        uk5Var5.I.t(M0, !fg6.a0, true);
                                                    }
                                                    gw1Var2.a1.o(1.0f, (-width2) + 7.33f);
                                                    gw1Var2.m1.addView(gw1Var2.a1, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    uk5 uk5Var6 = gw1Var2.a1;
                                                    uk5Var6.r0 = new nn1(gw1Var2, (byte) 28);
                                                    uk5Var6.w();
                                                    wk5.f.b();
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
                jyVar.b = true;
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
        jy[] jyVarArr = this.a;
        for (jy jyVar : jyVarArr) {
            if (jyVar != null) {
                iw1 iw1Var = (iw1) jyVar.c;
                float f2 = ((in0) jyVar.d).e * this.E;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                iw1Var.setVisibility(i);
                iw1Var.setAlpha(f2);
                iw1Var.setScaleX(ul.T1(0.4f, 1.0f, f2));
                iw1Var.setScaleY(ul.T1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = K;
        jy jyVar2 = jyVarArr[iArr2[0]];
        if (jyVar2 != null) {
            float M2 = ((in0) jyVar2.d).e * ul.M(54.0f);
            ((iw1) jyVar2.c).setTranslationX(ul.M(1.0f) + this.F);
            this.F += M2;
        }
        int i2 = 0;
        while (true) {
            iArr = L;
            if (i2 >= 4) {
                break;
            }
            jy jyVar3 = jyVarArr[iArr[i2]];
            if (jyVar3 != null) {
                iw1 iw1Var2 = (iw1) jyVar3.c;
                float M3 = ((in0) jyVar3.d).e * ul.M(54.0f);
                iw1Var2.setTranslationX(((getMeasuredWidth() - iw1Var2.getMeasuredWidth()) - ul.M(1.0f)) - this.G);
                this.G += M3;
            }
            i2++;
        }
        if (this.E < 1.0f) {
            jy jyVar4 = jyVarArr[iArr2[0]];
            if (jyVar4 != null) {
                iw1 iw1Var3 = (iw1) jyVar4.c;
                iw1Var3.setTranslationX(iw1Var3.getTranslationX() - ((1.0f - this.E) * this.F));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                jy jyVar5 = jyVarArr[iArr[i3]];
                if (jyVar5 != null) {
                    iw1 iw1Var4 = (iw1) jyVar5.c;
                    iw1Var4.setTranslationX(((1.0f - this.E) * this.G) + iw1Var4.getTranslationX());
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
            this.F = ul.T1(this.F, measuredWidth - ul.M(3.33f), f5);
            this.G = ul.T1(this.G, (getMeasuredWidth() - f) - ul.M(17.66f), f5);
        }
        lw1 lw1Var = this.d;
        if (lw1Var != null) {
            float f6 = this.F;
            float f7 = this.G;
            tb2 tb2Var = ((nm1) lw1Var).b.U;
            tb2Var.G = f6;
            tb2Var.H = f7;
            tb2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = ul.M(7.0f);
        int M3 = ul.M(7.0f);
        int i = K[0];
        jy[] jyVarArr = this.a;
        jy jyVar = jyVarArr[i];
        if (jyVar != null) {
            M2 += Math.round(((in0) jyVar.d).e * ul.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            jy jyVar2 = jyVarArr[L[i2]];
            if (jyVar2 != null) {
                M3 = Math.round(((in0) jyVar2.d).e * ul.M(54.0f)) + M3;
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
            jy[] jyVarArr = this.a;
            if (i < jyVarArr.length) {
                if (jyVarArr[i] == null) {
                    if (z) {
                        in0 in0Var = new in0((i << 16) | 1, this, n63.h, 300L, false);
                        iw1 d = iw1.d(getContext(), this.n, this.r, this.h, J[i], 48);
                        if (i == 1) {
                            d.setContentDescription(fg6.M0(2131746412, null));
                        } else if (i == 2) {
                            d.setContentDescription(fg6.M0(2131752300, null));
                        } else if (i == 0) {
                            d.setContentDescription(fg6.M0(2131745509, null));
                        } else if (i == 3) {
                            d.setContentDescription(fg6.M0(2131752854, null));
                        }
                        b7f.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new kb(this, i, (byte) 1));
                        addView(d, n0f.c(56.0f, 56));
                        jyVarArr[i] = new jy(d, in0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((in0) jyVarArr[i].d).a(z, z2);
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
            float measuredWidth = (getMeasuredWidth() - ul.M(10.0f)) - this.G;
            float measuredHeight = getMeasuredHeight() - ul.M(9.0f);
            RectF rectF = M;
            rectF.set(this.F + ul.M(10.0f), ul.M(9.0f), measuredWidth, measuredHeight);
            int i2 = this.I;
            Paint paint = this.H;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, ul.M(19.0f), ul.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = M;
            rectF.set(this.F + ul.M(1.0f), 0.0f, (getMeasuredWidth() - ul.M(1.0f)) - this.G, getMeasuredHeight());
            Rect rect = ul.Q;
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

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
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
            jy[] jyVarArr = this.a;
            if (i2 < jyVarArr.length && jyVarArr[i2] != null && i3 == 1) {
                b(true);
                a();
                invalidate();
            }
        }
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

    public void setOnButtonsTotalWidthChanged(lw1 lw1Var) {
        this.d = lw1Var;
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
        jy[] jyVarArr;
        for (jy jyVar : this.a) {
            if (jyVar != null) {
                ((iw1) jyVar.c).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
