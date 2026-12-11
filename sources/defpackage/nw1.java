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
public class nw1 extends FrameLayout implements za4, bwb {
    public static final int[] J = {2131232364, 2131231510, 2131231512, 2131232192, 2131232192};
    public static final int[] K = {0};
    public static final int[] L = {1, 2, 3, 4};
    public static final RectF M = new RectF();
    public float E;
    public float F;
    public float G;
    public final Paint H;
    public int I;
    public final ny[] a;
    public final View.OnClickListener[] b;
    public final pm1[] c;
    public mw1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final ewb h;
    public final tm0 n;
    public final jm0 r;
    public boolean s;
    public rm0 w;
    public final on0 x;
    public final on0 y;

    public nw1(Context context, ewb ewbVar, jm0 jm0Var, tm0 tm0Var) {
        super(context);
        this.a = new ny[5];
        this.b = new View.OnClickListener[5];
        this.c = new pm1[5];
        this.f = new HashSet();
        r63 r63Var = r63.h;
        this.x = new on0(99, this, r63Var, 320L, false);
        this.y = new on0(100, this, r63Var, 320L, false);
        this.H = new Paint(1);
        this.I = 0;
        this.n = tm0Var;
        this.r = jm0Var;
        this.h = ewbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        rj rjVar = gqc.a;
        frameLayout.setOutlineProvider(new eqc(0, am.M(22.0f)));
        addView(frameLayout, b1f.e(-1, 44, 16));
    }

    @Override
    public final void I(float f, int i) {
        ny nyVar;
        xl5 xl5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            ny[] nyVarArr = this.a;
            if (i2 < nyVarArr.length && (nyVar = nyVarArr[i2]) != null && i3 == 1 && ((on0) nyVar.d).f) {
                pm1 pm1Var = this.c[i2];
                if (pm1Var != null) {
                    final jw1 jw1Var = (jw1) nyVar.c;
                    boolean z = nyVar.b;
                    byte b = pm1Var.a;
                    final hw1 hw1Var = pm1Var.b;
                    switch (b) {
                        case 26:
                            if (hw1Var.Y0 == null && !z && (((xl5Var = hw1Var.a1) == null || !xl5Var.W) && zl5.h.c())) {
                                am.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        jw1 jw1Var2 = jw1Var;
                                        hw1 hw1Var2 = hw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (hw1Var2.getParentActivity() != null) {
                                                    float f2 = hw1Var2.w.f(2).d / am.p;
                                                    float width = ((jw1Var2.getWidth() / 2.0f) + (hw1Var2.m1.getWidth() - (jw1Var2.getX() + jw1Var2.getWidth()))) / am.p;
                                                    xl5 xl5Var2 = new xl5(hw1Var2.getParentActivity(), 3);
                                                    hw1Var2.Y0 = xl5Var2;
                                                    xl5Var2.setPadding(am.M(7.33f), 0, am.M(7.33f), 0);
                                                    hw1Var2.Y0.l(hw1Var2.L);
                                                    hw1Var2.Y0.q(false);
                                                    hw1Var2.Y0.u(jh6.M0(2131750204, null));
                                                    hw1Var2.Y0.o(1.0f, (-width) + 7.33f);
                                                    hw1Var2.m1.addView(hw1Var2.Y0, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    xl5 xl5Var3 = hw1Var2.Y0;
                                                    xl5Var3.r0 = new pn1(hw1Var2, (byte) 19);
                                                    xl5Var3.w();
                                                    zl5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (hw1Var2.getParentActivity() != null) {
                                                    float f3 = hw1Var2.w.f(2).d / am.p;
                                                    float width2 = ((jw1Var2.getWidth() / 2.0f) + (hw1Var2.m1.getWidth() - (jw1Var2.getX() + jw1Var2.getWidth()))) / am.p;
                                                    xl5 xl5Var4 = new xl5(hw1Var2.getParentActivity(), 3);
                                                    hw1Var2.a1 = xl5Var4;
                                                    xl5Var4.setPadding(am.M(7.33f), 0, am.M(7.33f), 0);
                                                    hw1Var2.a1.l(hw1Var2.L);
                                                    hw1Var2.a1.q(false);
                                                    xl5 xl5Var5 = hw1Var2.a1;
                                                    String M0 = jh6.M0(2131743996, null);
                                                    if (xl5Var5.getMeasuredWidth() < 0) {
                                                        xl5Var5.H = M0;
                                                    } else {
                                                        xl5Var5.I.t(M0, !jh6.a0, true);
                                                    }
                                                    hw1Var2.a1.o(1.0f, (-width2) + 7.33f);
                                                    hw1Var2.m1.addView(hw1Var2.a1, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    xl5 xl5Var6 = hw1Var2.a1;
                                                    xl5Var6.r0 = new pn1(hw1Var2, (byte) 28);
                                                    xl5Var6.w();
                                                    zl5.f.b();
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
                            if (hw1Var.a1 == null && !z && zl5.f.c()) {
                                am.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        jw1 jw1Var2 = jw1Var;
                                        hw1 hw1Var2 = hw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (hw1Var2.getParentActivity() != null) {
                                                    float f2 = hw1Var2.w.f(2).d / am.p;
                                                    float width = ((jw1Var2.getWidth() / 2.0f) + (hw1Var2.m1.getWidth() - (jw1Var2.getX() + jw1Var2.getWidth()))) / am.p;
                                                    xl5 xl5Var2 = new xl5(hw1Var2.getParentActivity(), 3);
                                                    hw1Var2.Y0 = xl5Var2;
                                                    xl5Var2.setPadding(am.M(7.33f), 0, am.M(7.33f), 0);
                                                    hw1Var2.Y0.l(hw1Var2.L);
                                                    hw1Var2.Y0.q(false);
                                                    hw1Var2.Y0.u(jh6.M0(2131750204, null));
                                                    hw1Var2.Y0.o(1.0f, (-width) + 7.33f);
                                                    hw1Var2.m1.addView(hw1Var2.Y0, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    xl5 xl5Var3 = hw1Var2.Y0;
                                                    xl5Var3.r0 = new pn1(hw1Var2, (byte) 19);
                                                    xl5Var3.w();
                                                    zl5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (hw1Var2.getParentActivity() != null) {
                                                    float f3 = hw1Var2.w.f(2).d / am.p;
                                                    float width2 = ((jw1Var2.getWidth() / 2.0f) + (hw1Var2.m1.getWidth() - (jw1Var2.getX() + jw1Var2.getWidth()))) / am.p;
                                                    xl5 xl5Var4 = new xl5(hw1Var2.getParentActivity(), 3);
                                                    hw1Var2.a1 = xl5Var4;
                                                    xl5Var4.setPadding(am.M(7.33f), 0, am.M(7.33f), 0);
                                                    hw1Var2.a1.l(hw1Var2.L);
                                                    hw1Var2.a1.q(false);
                                                    xl5 xl5Var5 = hw1Var2.a1;
                                                    String M0 = jh6.M0(2131743996, null);
                                                    if (xl5Var5.getMeasuredWidth() < 0) {
                                                        xl5Var5.H = M0;
                                                    } else {
                                                        xl5Var5.I.t(M0, !jh6.a0, true);
                                                    }
                                                    hw1Var2.a1.o(1.0f, (-width2) + 7.33f);
                                                    hw1Var2.m1.addView(hw1Var2.a1, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    xl5 xl5Var6 = hw1Var2.a1;
                                                    xl5Var6.r0 = new pn1(hw1Var2, (byte) 28);
                                                    xl5Var6.w();
                                                    zl5.f.b();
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
                nyVar.b = true;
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
        ny[] nyVarArr = this.a;
        for (ny nyVar : nyVarArr) {
            if (nyVar != null) {
                jw1 jw1Var = (jw1) nyVar.c;
                float f2 = ((on0) nyVar.d).e * this.E;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                jw1Var.setVisibility(i);
                jw1Var.setAlpha(f2);
                jw1Var.setScaleX(am.U1(0.4f, 1.0f, f2));
                jw1Var.setScaleY(am.U1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = K;
        ny nyVar2 = nyVarArr[iArr2[0]];
        if (nyVar2 != null) {
            float M2 = ((on0) nyVar2.d).e * am.M(54.0f);
            ((jw1) nyVar2.c).setTranslationX(am.M(1.0f) + this.F);
            this.F += M2;
        }
        int i2 = 0;
        while (true) {
            iArr = L;
            if (i2 >= 4) {
                break;
            }
            ny nyVar3 = nyVarArr[iArr[i2]];
            if (nyVar3 != null) {
                jw1 jw1Var2 = (jw1) nyVar3.c;
                float M3 = ((on0) nyVar3.d).e * am.M(54.0f);
                jw1Var2.setTranslationX(((getMeasuredWidth() - jw1Var2.getMeasuredWidth()) - am.M(1.0f)) - this.G);
                this.G += M3;
            }
            i2++;
        }
        if (this.E < 1.0f) {
            ny nyVar4 = nyVarArr[iArr2[0]];
            if (nyVar4 != null) {
                jw1 jw1Var3 = (jw1) nyVar4.c;
                jw1Var3.setTranslationX(jw1Var3.getTranslationX() - ((1.0f - this.E) * this.F));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                ny nyVar5 = nyVarArr[iArr[i3]];
                if (nyVar5 != null) {
                    jw1 jw1Var4 = (jw1) nyVar5.c;
                    jw1Var4.setTranslationX(((1.0f - this.E) * this.G) + jw1Var4.getTranslationX());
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
            this.F = am.U1(this.F, measuredWidth - am.M(3.33f), f5);
            this.G = am.U1(this.G, (getMeasuredWidth() - f) - am.M(17.66f), f5);
        }
        mw1 mw1Var = this.d;
        if (mw1Var != null) {
            float f6 = this.F;
            float f7 = this.G;
            wb2 wb2Var = ((pm1) mw1Var).b.U;
            wb2Var.G = f6;
            wb2Var.H = f7;
            wb2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = am.M(7.0f);
        int M3 = am.M(7.0f);
        int i = K[0];
        ny[] nyVarArr = this.a;
        ny nyVar = nyVarArr[i];
        if (nyVar != null) {
            M2 += Math.round(((on0) nyVar.d).e * am.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            ny nyVar2 = nyVarArr[L[i2]];
            if (nyVar2 != null) {
                M3 = Math.round(((on0) nyVar2.d).e * am.M(54.0f)) + M3;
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
            ny[] nyVarArr = this.a;
            if (i < nyVarArr.length) {
                if (nyVarArr[i] == null) {
                    if (z) {
                        on0 on0Var = new on0((i << 16) | 1, this, r63.h, 300L, false);
                        jw1 d = jw1.d(getContext(), this.n, this.r, this.h, J[i], 48);
                        if (i == 1) {
                            d.setContentDescription(jh6.M0(2131746395, null));
                        } else if (i == 2) {
                            d.setContentDescription(jh6.M0(2131752301, null));
                        } else if (i == 0) {
                            d.setContentDescription(jh6.M0(2131745492, null));
                        } else if (i == 3) {
                            d.setContentDescription(jh6.M0(2131752855, null));
                        }
                        n7f.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new kb(this, i, (byte) 1));
                        addView(d, b1f.c(56.0f, 56));
                        nyVarArr[i] = new ny(d, on0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((on0) nyVarArr[i].d).a(z, z2);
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
            float measuredWidth = (getMeasuredWidth() - am.M(10.0f)) - this.G;
            float measuredHeight = getMeasuredHeight() - am.M(9.0f);
            RectF rectF = M;
            rectF.set(this.F + am.M(10.0f), am.M(9.0f), measuredWidth, measuredHeight);
            int i2 = this.I;
            Paint paint = this.H;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, am.M(19.0f), am.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = M;
            rectF.set(this.F + am.M(1.0f), 0.0f, (getMeasuredWidth() - am.M(1.0f)) - this.G, getMeasuredHeight());
            Rect rect = am.Q;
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
    public final void q(int i, float f, float f2, ab4 ab4Var) {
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
            ny[] nyVarArr = this.a;
            if (i2 < nyVarArr.length && nyVarArr[i2] != null && i3 == 1) {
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

    public void setOnButtonsTotalWidthChanged(mw1 mw1Var) {
        this.d = mw1Var;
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
        ny[] nyVarArr;
        for (ny nyVar : this.a) {
            if (nyVar != null) {
                ((jw1) nyVar.c).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
