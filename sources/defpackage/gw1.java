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
public class gw1 extends FrameLayout implements nb4, h0c {
    public static final int[] J = {2131232368, 2131231512, 2131231514, 2131232196, 2131232196};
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
    public final km1[] c;
    public fw1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final k0c h;
    public final sm0 n;
    public final im0 r;
    public boolean s;
    public qm0 w;
    public final mn0 x;
    public final mn0 y;

    public gw1(Context context, k0c k0cVar, im0 im0Var, sm0 sm0Var) {
        super(context);
        this.a = new oy[5];
        this.b = new View.OnClickListener[5];
        this.c = new km1[5];
        this.f = new HashSet();
        a73 a73Var = a73.h;
        this.x = new mn0(99, this, a73Var, 320L, false);
        this.y = new mn0(100, this, a73Var, 320L, false);
        this.H = new Paint(1);
        this.I = 0;
        this.n = sm0Var;
        this.r = im0Var;
        this.h = k0cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        sj sjVar = svc.a;
        frameLayout.setOutlineProvider(new qvc(0, bm.M(22.0f)));
        addView(frameLayout, n6f.e(-1, 44, 16));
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
                cw1 cw1Var = (cw1) oyVar.c;
                float f2 = ((mn0) oyVar.d).e * this.E;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                cw1Var.setVisibility(i);
                cw1Var.setAlpha(f2);
                cw1Var.setScaleX(bm.V1(0.4f, 1.0f, f2));
                cw1Var.setScaleY(bm.V1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = K;
        oy oyVar2 = oyVarArr[iArr2[0]];
        if (oyVar2 != null) {
            float M2 = ((mn0) oyVar2.d).e * bm.M(54.0f);
            ((cw1) oyVar2.c).setTranslationX(bm.M(1.0f) + this.F);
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
                cw1 cw1Var2 = (cw1) oyVar3.c;
                float M3 = ((mn0) oyVar3.d).e * bm.M(54.0f);
                cw1Var2.setTranslationX(((getMeasuredWidth() - cw1Var2.getMeasuredWidth()) - bm.M(1.0f)) - this.G);
                this.G += M3;
            }
            i2++;
        }
        if (this.E < 1.0f) {
            oy oyVar4 = oyVarArr[iArr2[0]];
            if (oyVar4 != null) {
                cw1 cw1Var3 = (cw1) oyVar4.c;
                cw1Var3.setTranslationX(cw1Var3.getTranslationX() - ((1.0f - this.E) * this.F));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                oy oyVar5 = oyVarArr[iArr[i3]];
                if (oyVar5 != null) {
                    cw1 cw1Var4 = (cw1) oyVar5.c;
                    cw1Var4.setTranslationX(((1.0f - this.E) * this.G) + cw1Var4.getTranslationX());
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
            this.F = bm.V1(this.F, measuredWidth - bm.M(3.33f), f5);
            this.G = bm.V1(this.G, (getMeasuredWidth() - f) - bm.M(17.66f), f5);
        }
        fw1 fw1Var = this.d;
        if (fw1Var != null) {
            float f6 = this.F;
            float f7 = this.G;
            zb2 zb2Var = ((km1) fw1Var).b.V;
            zb2Var.G = f6;
            zb2Var.H = f7;
            zb2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = bm.M(7.0f);
        int M3 = bm.M(7.0f);
        int i = K[0];
        oy[] oyVarArr = this.a;
        oy oyVar = oyVarArr[i];
        if (oyVar != null) {
            M2 += Math.round(((mn0) oyVar.d).e * bm.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            oy oyVar2 = oyVarArr[L[i2]];
            if (oyVar2 != null) {
                M3 = Math.round(((mn0) oyVar2.d).e * bm.M(54.0f)) + M3;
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
                        mn0 mn0Var = new mn0((i << 16) | 1, this, a73.h, 300L, false);
                        cw1 d = cw1.d(getContext(), this.n, this.r, this.h, J[i], 48);
                        if (i == 1) {
                            d.setContentDescription(wi6.M0(2131746329, null));
                        } else if (i == 2) {
                            d.setContentDescription(wi6.M0(2131752298, null));
                        } else if (i == 0) {
                            d.setContentDescription(wi6.M0(2131745426, null));
                        } else if (i == 3) {
                            d.setContentDescription(wi6.M0(2131752855, null));
                        }
                        bdf.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new lb(this, i, (byte) 1));
                        addView(d, n6f.c(56.0f, 56));
                        oyVarArr[i] = new oy(d, mn0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((mn0) oyVarArr[i].d).a(z, z2);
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
    public final void o0(float f, int i) {
        oy oyVar;
        in5 in5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            oy[] oyVarArr = this.a;
            if (i2 < oyVarArr.length && (oyVar = oyVarArr[i2]) != null && i3 == 1 && ((mn0) oyVar.d).f) {
                km1 km1Var = this.c[i2];
                if (km1Var != null) {
                    final cw1 cw1Var = (cw1) oyVar.c;
                    boolean z = oyVar.b;
                    byte b = km1Var.a;
                    final zv1 zv1Var = km1Var.b;
                    switch (b) {
                        case 27:
                            if (zv1Var.Z0 == null && !z && (((in5Var = zv1Var.b1) == null || !in5Var.W) && kn5.h.c())) {
                                bm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        cw1 cw1Var2 = cw1Var;
                                        zv1 zv1Var2 = zv1Var;
                                        switch (b2) {
                                            case 0:
                                                if (zv1Var2.getParentActivity() != null) {
                                                    float f2 = zv1Var2.w.f(2).d / bm.p;
                                                    float width = ((cw1Var2.getWidth() / 2.0f) + (zv1Var2.n1.getWidth() - (cw1Var2.getX() + cw1Var2.getWidth()))) / bm.p;
                                                    in5 in5Var2 = new in5(zv1Var2.getParentActivity(), 3);
                                                    zv1Var2.Z0 = in5Var2;
                                                    in5Var2.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    zv1Var2.Z0.l(zv1Var2.M);
                                                    zv1Var2.Z0.q(false);
                                                    zv1Var2.Z0.u(wi6.M0(2131750163, null));
                                                    zv1Var2.Z0.o(1.0f, (-width) + 7.33f);
                                                    zv1Var2.n1.addView(zv1Var2.Z0, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    in5 in5Var3 = zv1Var2.Z0;
                                                    in5Var3.r0 = new an1(zv1Var2, (byte) 20);
                                                    in5Var3.x();
                                                    kn5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (zv1Var2.getParentActivity() != null) {
                                                    float f3 = zv1Var2.w.f(2).d / bm.p;
                                                    float width2 = ((cw1Var2.getWidth() / 2.0f) + (zv1Var2.n1.getWidth() - (cw1Var2.getX() + cw1Var2.getWidth()))) / bm.p;
                                                    in5 in5Var4 = new in5(zv1Var2.getParentActivity(), 3);
                                                    zv1Var2.b1 = in5Var4;
                                                    in5Var4.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    zv1Var2.b1.l(zv1Var2.M);
                                                    zv1Var2.b1.q(false);
                                                    zv1Var2.b1.v(wi6.M0(2131743901, null), true);
                                                    zv1Var2.b1.o(1.0f, (-width2) + 7.33f);
                                                    zv1Var2.n1.addView(zv1Var2.b1, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    in5 in5Var5 = zv1Var2.b1;
                                                    in5Var5.r0 = new an1(zv1Var2, (byte) 29);
                                                    in5Var5.x();
                                                    kn5.f.b();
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
                            if (zv1Var.b1 == null && !z && kn5.f.c()) {
                                bm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        cw1 cw1Var2 = cw1Var;
                                        zv1 zv1Var2 = zv1Var;
                                        switch (b2) {
                                            case 0:
                                                if (zv1Var2.getParentActivity() != null) {
                                                    float f2 = zv1Var2.w.f(2).d / bm.p;
                                                    float width = ((cw1Var2.getWidth() / 2.0f) + (zv1Var2.n1.getWidth() - (cw1Var2.getX() + cw1Var2.getWidth()))) / bm.p;
                                                    in5 in5Var2 = new in5(zv1Var2.getParentActivity(), 3);
                                                    zv1Var2.Z0 = in5Var2;
                                                    in5Var2.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    zv1Var2.Z0.l(zv1Var2.M);
                                                    zv1Var2.Z0.q(false);
                                                    zv1Var2.Z0.u(wi6.M0(2131750163, null));
                                                    zv1Var2.Z0.o(1.0f, (-width) + 7.33f);
                                                    zv1Var2.n1.addView(zv1Var2.Z0, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    in5 in5Var3 = zv1Var2.Z0;
                                                    in5Var3.r0 = new an1(zv1Var2, (byte) 20);
                                                    in5Var3.x();
                                                    kn5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (zv1Var2.getParentActivity() != null) {
                                                    float f3 = zv1Var2.w.f(2).d / bm.p;
                                                    float width2 = ((cw1Var2.getWidth() / 2.0f) + (zv1Var2.n1.getWidth() - (cw1Var2.getX() + cw1Var2.getWidth()))) / bm.p;
                                                    in5 in5Var4 = new in5(zv1Var2.getParentActivity(), 3);
                                                    zv1Var2.b1 = in5Var4;
                                                    in5Var4.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                                                    zv1Var2.b1.l(zv1Var2.M);
                                                    zv1Var2.b1.q(false);
                                                    zv1Var2.b1.v(wi6.M0(2131743901, null), true);
                                                    zv1Var2.b1.o(1.0f, (-width2) + 7.33f);
                                                    zv1Var2.n1.addView(zv1Var2.b1, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    in5 in5Var5 = zv1Var2.b1;
                                                    in5Var5.r0 = new an1(zv1Var2, (byte) 29);
                                                    in5Var5.x();
                                                    kn5.f.b();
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

    public void setOnButtonsTotalWidthChanged(fw1 fw1Var) {
        this.d = fw1Var;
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
                ((cw1) oyVar.c).updateColors();
            }
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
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
