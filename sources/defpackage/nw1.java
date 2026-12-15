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
public class nw1 extends FrameLayout implements nb4, oxb {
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
    public final om1[] c;
    public mw1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final rxb h;
    public final tm0 n;
    public final jm0 r;
    public boolean s;
    public rm0 w;
    public final on0 x;
    public final on0 y;

    public nw1(Context context, rxb rxbVar, jm0 jm0Var, tm0 tm0Var) {
        super(context);
        this.a = new oy[5];
        this.b = new View.OnClickListener[5];
        this.c = new om1[5];
        this.f = new HashSet();
        f73 f73Var = f73.h;
        this.x = new on0(99, this, f73Var, 320L, false);
        this.y = new on0(100, this, f73Var, 320L, false);
        this.H = new Paint(1);
        this.I = 0;
        this.n = tm0Var;
        this.r = jm0Var;
        this.h = rxbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        sj sjVar = zrc.a;
        frameLayout.setOutlineProvider(new xrc(0, bm.M(22.0f)));
        addView(frameLayout, x2f.e(-1, 44, 16));
    }

    @Override
    public final void F(float f, int i) {
        oy oyVar;
        sm5 sm5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            oy[] oyVarArr = this.a;
            if (i2 < oyVarArr.length && (oyVar = oyVarArr[i2]) != null && i3 == 1 && ((on0) oyVar.d).f) {
                om1 om1Var = this.c[i2];
                if (om1Var != null) {
                    final jw1 jw1Var = (jw1) oyVar.c;
                    boolean z = oyVar.b;
                    byte b = om1Var.a;
                    final gw1 gw1Var = om1Var.b;
                    switch (b) {
                        case 26:
                            if (gw1Var.Y0 == null && !z && (((sm5Var = gw1Var.a1) == null || !sm5Var.W) && um5.h.c())) {
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        jw1 jw1Var2 = jw1Var;
                                        gw1 gw1Var2 = gw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (gw1Var2.getParentActivity() != null) {
                                                    float f2 = gw1Var2.w.f(2).d / bm.p;
                                                    float width = ((jw1Var2.getWidth() / 2.0f) + (gw1Var2.m1.getWidth() - (jw1Var2.getX() + jw1Var2.getWidth()))) / bm.p;
                                                    sm5 sm5Var2 = new sm5(gw1Var2.getParentActivity(), 3);
                                                    gw1Var2.Y0 = sm5Var2;
                                                    sm5Var2.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    gw1Var2.Y0.l(gw1Var2.L);
                                                    gw1Var2.Y0.q(false);
                                                    gw1Var2.Y0.u(fi6.M0(2131750200, null));
                                                    gw1Var2.Y0.o(1.0f, (-width) + 7.33f);
                                                    gw1Var2.m1.addView(gw1Var2.Y0, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    sm5 sm5Var3 = gw1Var2.Y0;
                                                    sm5Var3.r0 = new on1(gw1Var2, (byte) 19);
                                                    sm5Var3.w();
                                                    um5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (gw1Var2.getParentActivity() != null) {
                                                    float f3 = gw1Var2.w.f(2).d / bm.p;
                                                    float width2 = ((jw1Var2.getWidth() / 2.0f) + (gw1Var2.m1.getWidth() - (jw1Var2.getX() + jw1Var2.getWidth()))) / bm.p;
                                                    sm5 sm5Var4 = new sm5(gw1Var2.getParentActivity(), 3);
                                                    gw1Var2.a1 = sm5Var4;
                                                    sm5Var4.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    gw1Var2.a1.l(gw1Var2.L);
                                                    gw1Var2.a1.q(false);
                                                    sm5 sm5Var5 = gw1Var2.a1;
                                                    String M0 = fi6.M0(2131743980, null);
                                                    if (sm5Var5.getMeasuredWidth() < 0) {
                                                        sm5Var5.H = M0;
                                                    } else {
                                                        sm5Var5.I.t(M0, !fi6.a0, true);
                                                    }
                                                    gw1Var2.a1.o(1.0f, (-width2) + 7.33f);
                                                    gw1Var2.m1.addView(gw1Var2.a1, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    sm5 sm5Var6 = gw1Var2.a1;
                                                    sm5Var6.r0 = new on1(gw1Var2, (byte) 28);
                                                    sm5Var6.w();
                                                    um5.f.b();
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
                            if (gw1Var.a1 == null && !z && um5.f.c()) {
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        jw1 jw1Var2 = jw1Var;
                                        gw1 gw1Var2 = gw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (gw1Var2.getParentActivity() != null) {
                                                    float f2 = gw1Var2.w.f(2).d / bm.p;
                                                    float width = ((jw1Var2.getWidth() / 2.0f) + (gw1Var2.m1.getWidth() - (jw1Var2.getX() + jw1Var2.getWidth()))) / bm.p;
                                                    sm5 sm5Var2 = new sm5(gw1Var2.getParentActivity(), 3);
                                                    gw1Var2.Y0 = sm5Var2;
                                                    sm5Var2.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    gw1Var2.Y0.l(gw1Var2.L);
                                                    gw1Var2.Y0.q(false);
                                                    gw1Var2.Y0.u(fi6.M0(2131750200, null));
                                                    gw1Var2.Y0.o(1.0f, (-width) + 7.33f);
                                                    gw1Var2.m1.addView(gw1Var2.Y0, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    sm5 sm5Var3 = gw1Var2.Y0;
                                                    sm5Var3.r0 = new on1(gw1Var2, (byte) 19);
                                                    sm5Var3.w();
                                                    um5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (gw1Var2.getParentActivity() != null) {
                                                    float f3 = gw1Var2.w.f(2).d / bm.p;
                                                    float width2 = ((jw1Var2.getWidth() / 2.0f) + (gw1Var2.m1.getWidth() - (jw1Var2.getX() + jw1Var2.getWidth()))) / bm.p;
                                                    sm5 sm5Var4 = new sm5(gw1Var2.getParentActivity(), 3);
                                                    gw1Var2.a1 = sm5Var4;
                                                    sm5Var4.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    gw1Var2.a1.l(gw1Var2.L);
                                                    gw1Var2.a1.q(false);
                                                    sm5 sm5Var5 = gw1Var2.a1;
                                                    String M0 = fi6.M0(2131743980, null);
                                                    if (sm5Var5.getMeasuredWidth() < 0) {
                                                        sm5Var5.H = M0;
                                                    } else {
                                                        sm5Var5.I.t(M0, !fi6.a0, true);
                                                    }
                                                    gw1Var2.a1.o(1.0f, (-width2) + 7.33f);
                                                    gw1Var2.m1.addView(gw1Var2.a1, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    sm5 sm5Var6 = gw1Var2.a1;
                                                    sm5Var6.r0 = new on1(gw1Var2, (byte) 28);
                                                    sm5Var6.w();
                                                    um5.f.b();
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
                jw1 jw1Var = (jw1) oyVar.c;
                float f2 = ((on0) oyVar.d).e * this.E;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                jw1Var.setVisibility(i);
                jw1Var.setAlpha(f2);
                jw1Var.setScaleX(bm.U1(0.4f, 1.0f, f2));
                jw1Var.setScaleY(bm.U1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = K;
        oy oyVar2 = oyVarArr[iArr2[0]];
        if (oyVar2 != null) {
            float M2 = ((on0) oyVar2.d).e * bm.M(54.0f);
            ((jw1) oyVar2.c).setTranslationX(bm.M(1.0f) + this.F);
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
                jw1 jw1Var2 = (jw1) oyVar3.c;
                float M3 = ((on0) oyVar3.d).e * bm.M(54.0f);
                jw1Var2.setTranslationX(((getMeasuredWidth() - jw1Var2.getMeasuredWidth()) - bm.M(1.0f)) - this.G);
                this.G += M3;
            }
            i2++;
        }
        if (this.E < 1.0f) {
            oy oyVar4 = oyVarArr[iArr2[0]];
            if (oyVar4 != null) {
                jw1 jw1Var3 = (jw1) oyVar4.c;
                jw1Var3.setTranslationX(jw1Var3.getTranslationX() - ((1.0f - this.E) * this.F));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                oy oyVar5 = oyVarArr[iArr[i3]];
                if (oyVar5 != null) {
                    jw1 jw1Var4 = (jw1) oyVar5.c;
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
            this.F = bm.U1(this.F, measuredWidth - bm.M(3.33f), f5);
            this.G = bm.U1(this.G, (getMeasuredWidth() - f) - bm.M(17.66f), f5);
        }
        mw1 mw1Var = this.d;
        if (mw1Var != null) {
            float f6 = this.F;
            float f7 = this.G;
            ac2 ac2Var = ((om1) mw1Var).b.U;
            ac2Var.G = f6;
            ac2Var.H = f7;
            ac2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = bm.M(7.0f);
        int M3 = bm.M(7.0f);
        int i = K[0];
        oy[] oyVarArr = this.a;
        oy oyVar = oyVarArr[i];
        if (oyVar != null) {
            M2 += Math.round(((on0) oyVar.d).e * bm.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            oy oyVar2 = oyVarArr[L[i2]];
            if (oyVar2 != null) {
                M3 = Math.round(((on0) oyVar2.d).e * bm.M(54.0f)) + M3;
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
                        on0 on0Var = new on0((i << 16) | 1, this, f73.h, 300L, false);
                        jw1 d = jw1.d(getContext(), this.n, this.r, this.h, J[i], 48);
                        if (i == 1) {
                            d.setContentDescription(fi6.M0(2131746379, null));
                        } else if (i == 2) {
                            d.setContentDescription(fi6.M0(2131752301, null));
                        } else if (i == 0) {
                            d.setContentDescription(fi6.M0(2131745476, null));
                        } else if (i == 3) {
                            d.setContentDescription(fi6.M0(2131752855, null));
                        }
                        h9f.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new lb(this, i, (byte) 1));
                        addView(d, x2f.c(56.0f, 56));
                        oyVarArr[i] = new oy(d, on0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((on0) oyVarArr[i].d).a(z, z2);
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
        oy[] oyVarArr;
        for (oy oyVar : this.a) {
            if (oyVar != null) {
                ((jw1) oyVar.c).updateColors();
            }
        }
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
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
    public final void addColorKeys(HashSet hashSet) {
    }
}
