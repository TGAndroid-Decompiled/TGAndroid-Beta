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
public class uv1 extends FrameLayout implements y94, xsb {
    public static final int[] J = {2131232362, 2131231510, 2131231512, 2131232190, 2131232190};
    public static final int[] K = {0};
    public static final int[] L = {1, 2, 3, 4};
    public static final RectF M = new RectF();
    public float E;
    public float F;
    public float G;
    public final Paint H;
    public int I;
    public final px[] a;
    public final View.OnClickListener[] b;
    public final sl1[] c;
    public tv1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final atb h;
    public final wl0 n;
    public final ml0 r;
    public boolean s;
    public ul0 w;
    public final qm0 x;
    public final qm0 y;

    public uv1(Context context, atb atbVar, ml0 ml0Var, wl0 wl0Var) {
        super(context);
        this.a = new px[5];
        this.b = new View.OnClickListener[5];
        this.c = new sl1[5];
        this.f = new HashSet();
        q53 q53Var = q53.h;
        this.x = new qm0(99, this, q53Var, 320L, false);
        this.y = new qm0(100, this, q53Var, 320L, false);
        this.H = new Paint(1);
        this.I = 0;
        this.n = wl0Var;
        this.r = ml0Var;
        this.h = atbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        xi xiVar = fnc.a;
        frameLayout.setOutlineProvider(new dnc(0, gl.M(22.0f)));
        addView(frameLayout, vxe.e(-1, 44, 16));
    }

    @Override
    public final void D(float f, int i) {
        px pxVar;
        kj5 kj5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            px[] pxVarArr = this.a;
            if (i2 < pxVarArr.length && (pxVar = pxVarArr[i2]) != null && i3 == 1 && ((qm0) pxVar.d).f) {
                sl1 sl1Var = this.c[i2];
                if (sl1Var != null) {
                    final qv1 qv1Var = (qv1) pxVar.c;
                    boolean z = pxVar.b;
                    byte b = sl1Var.a;
                    final ov1 ov1Var = sl1Var.b;
                    switch (b) {
                        case 26:
                            if (ov1Var.Y0 == null && !z && (((kj5Var = ov1Var.a1) == null || !kj5Var.W) && mj5.h.c())) {
                                gl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        qv1 qv1Var2 = qv1Var;
                                        ov1 ov1Var2 = ov1Var;
                                        switch (b2) {
                                            case 0:
                                                if (ov1Var2.getParentActivity() != null) {
                                                    float f2 = ov1Var2.w.f(2).d / gl.p;
                                                    float width = ((qv1Var2.getWidth() / 2.0f) + (ov1Var2.m1.getWidth() - (qv1Var2.getX() + qv1Var2.getWidth()))) / gl.p;
                                                    kj5 kj5Var2 = new kj5(ov1Var2.getParentActivity(), 3);
                                                    ov1Var2.a1 = kj5Var2;
                                                    kj5Var2.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                                                    ov1Var2.a1.l(ov1Var2.L);
                                                    ov1Var2.a1.q(false);
                                                    kj5 kj5Var3 = ov1Var2.a1;
                                                    String M0 = ue6.M0(2131744064, null);
                                                    if (kj5Var3.getMeasuredWidth() < 0) {
                                                        kj5Var3.H = M0;
                                                    } else {
                                                        kj5Var3.I.t(M0, !ue6.a0, true);
                                                    }
                                                    ov1Var2.a1.o(1.0f, (-width) + 7.33f);
                                                    ov1Var2.m1.addView(ov1Var2.a1, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    kj5 kj5Var4 = ov1Var2.a1;
                                                    kj5Var4.r0 = new vm1(ov1Var2, (byte) 26);
                                                    kj5Var4.w();
                                                    mj5.f.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (ov1Var2.getParentActivity() != null) {
                                                    float f3 = ov1Var2.w.f(2).d / gl.p;
                                                    float width2 = ((qv1Var2.getWidth() / 2.0f) + (ov1Var2.m1.getWidth() - (qv1Var2.getX() + qv1Var2.getWidth()))) / gl.p;
                                                    kj5 kj5Var5 = new kj5(ov1Var2.getParentActivity(), 3);
                                                    ov1Var2.Y0 = kj5Var5;
                                                    kj5Var5.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                                                    ov1Var2.Y0.l(ov1Var2.L);
                                                    ov1Var2.Y0.q(false);
                                                    ov1Var2.Y0.u(ue6.M0(2131750202, null));
                                                    ov1Var2.Y0.o(1.0f, (-width2) + 7.33f);
                                                    ov1Var2.m1.addView(ov1Var2.Y0, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    kj5 kj5Var6 = ov1Var2.Y0;
                                                    kj5Var6.r0 = new vm1(ov1Var2, (byte) 10);
                                                    kj5Var6.w();
                                                    mj5.h.b();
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
                            if (ov1Var.a1 == null && !z && mj5.f.c()) {
                                gl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        qv1 qv1Var2 = qv1Var;
                                        ov1 ov1Var2 = ov1Var;
                                        switch (b2) {
                                            case 0:
                                                if (ov1Var2.getParentActivity() != null) {
                                                    float f2 = ov1Var2.w.f(2).d / gl.p;
                                                    float width = ((qv1Var2.getWidth() / 2.0f) + (ov1Var2.m1.getWidth() - (qv1Var2.getX() + qv1Var2.getWidth()))) / gl.p;
                                                    kj5 kj5Var2 = new kj5(ov1Var2.getParentActivity(), 3);
                                                    ov1Var2.a1 = kj5Var2;
                                                    kj5Var2.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                                                    ov1Var2.a1.l(ov1Var2.L);
                                                    ov1Var2.a1.q(false);
                                                    kj5 kj5Var3 = ov1Var2.a1;
                                                    String M0 = ue6.M0(2131744064, null);
                                                    if (kj5Var3.getMeasuredWidth() < 0) {
                                                        kj5Var3.H = M0;
                                                    } else {
                                                        kj5Var3.I.t(M0, !ue6.a0, true);
                                                    }
                                                    ov1Var2.a1.o(1.0f, (-width) + 7.33f);
                                                    ov1Var2.m1.addView(ov1Var2.a1, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    kj5 kj5Var4 = ov1Var2.a1;
                                                    kj5Var4.r0 = new vm1(ov1Var2, (byte) 26);
                                                    kj5Var4.w();
                                                    mj5.f.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (ov1Var2.getParentActivity() != null) {
                                                    float f3 = ov1Var2.w.f(2).d / gl.p;
                                                    float width2 = ((qv1Var2.getWidth() / 2.0f) + (ov1Var2.m1.getWidth() - (qv1Var2.getX() + qv1Var2.getWidth()))) / gl.p;
                                                    kj5 kj5Var5 = new kj5(ov1Var2.getParentActivity(), 3);
                                                    ov1Var2.Y0 = kj5Var5;
                                                    kj5Var5.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                                                    ov1Var2.Y0.l(ov1Var2.L);
                                                    ov1Var2.Y0.q(false);
                                                    ov1Var2.Y0.u(ue6.M0(2131750202, null));
                                                    ov1Var2.Y0.o(1.0f, (-width2) + 7.33f);
                                                    ov1Var2.m1.addView(ov1Var2.Y0, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    kj5 kj5Var6 = ov1Var2.Y0;
                                                    kj5Var6.r0 = new vm1(ov1Var2, (byte) 10);
                                                    kj5Var6.w();
                                                    mj5.h.b();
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
                pxVar.b = true;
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
        px[] pxVarArr = this.a;
        for (px pxVar : pxVarArr) {
            if (pxVar != null) {
                qv1 qv1Var = (qv1) pxVar.c;
                float f2 = ((qm0) pxVar.d).e * this.E;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                qv1Var.setVisibility(i);
                qv1Var.setAlpha(f2);
                qv1Var.setScaleX(gl.S1(0.4f, 1.0f, f2));
                qv1Var.setScaleY(gl.S1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = K;
        px pxVar2 = pxVarArr[iArr2[0]];
        if (pxVar2 != null) {
            float M2 = ((qm0) pxVar2.d).e * gl.M(54.0f);
            ((qv1) pxVar2.c).setTranslationX(gl.M(1.0f) + this.F);
            this.F += M2;
        }
        int i2 = 0;
        while (true) {
            iArr = L;
            if (i2 >= 4) {
                break;
            }
            px pxVar3 = pxVarArr[iArr[i2]];
            if (pxVar3 != null) {
                qv1 qv1Var2 = (qv1) pxVar3.c;
                float M3 = ((qm0) pxVar3.d).e * gl.M(54.0f);
                qv1Var2.setTranslationX(((getMeasuredWidth() - qv1Var2.getMeasuredWidth()) - gl.M(1.0f)) - this.G);
                this.G += M3;
            }
            i2++;
        }
        if (this.E < 1.0f) {
            px pxVar4 = pxVarArr[iArr2[0]];
            if (pxVar4 != null) {
                qv1 qv1Var3 = (qv1) pxVar4.c;
                qv1Var3.setTranslationX(qv1Var3.getTranslationX() - ((1.0f - this.E) * this.F));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                px pxVar5 = pxVarArr[iArr[i3]];
                if (pxVar5 != null) {
                    qv1 qv1Var4 = (qv1) pxVar5.c;
                    qv1Var4.setTranslationX(((1.0f - this.E) * this.G) + qv1Var4.getTranslationX());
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
            this.F = gl.S1(this.F, measuredWidth - gl.M(3.33f), f5);
            this.G = gl.S1(this.G, (getMeasuredWidth() - f) - gl.M(17.66f), f5);
        }
        tv1 tv1Var = this.d;
        if (tv1Var != null) {
            float f6 = this.F;
            float f7 = this.G;
            bb2 bb2Var = ((sl1) tv1Var).b.U;
            bb2Var.G = f6;
            bb2Var.H = f7;
            bb2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int i;
        int i2;
        int M2 = gl.M(7.0f);
        int M3 = gl.M(7.0f);
        int i3 = K[0];
        px[] pxVarArr = this.a;
        px pxVar = pxVarArr[i3];
        if (pxVar != null) {
            if (((qm0) pxVar.d).f) {
                i2 = gl.M(54.0f);
            } else {
                i2 = 0;
            }
            M2 += i2;
        }
        for (int i4 = 0; i4 < 4; i4++) {
            px pxVar2 = pxVarArr[L[i4]];
            if (pxVar2 != null) {
                if (((qm0) pxVar2.d).f) {
                    i = gl.M(54.0f);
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
            px[] pxVarArr = this.a;
            if (i < pxVarArr.length) {
                if (pxVarArr[i] == null) {
                    if (z) {
                        qm0 qm0Var = new qm0((i << 16) | 1, this, q53.h, 300L, false);
                        qv1 d = qv1.d(getContext(), this.n, this.r, this.h, J[i], 48);
                        if (i == 1) {
                            d.setContentDescription(ue6.M0(2131746451, null));
                        } else if (i == 2) {
                            d.setContentDescription(ue6.M0(2131752299, null));
                        } else if (i == 0) {
                            d.setContentDescription(ue6.M0(2131745551, null));
                        } else if (i == 3) {
                            d.setContentDescription(ue6.M0(2131752853, null));
                        }
                        g4f.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new hb(this, i, (byte) 1));
                        addView(d, vxe.c(56.0f, 56));
                        pxVarArr[i] = new px(d, qm0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((qm0) pxVarArr[i].d).a(z, z2);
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
            float measuredWidth = (getMeasuredWidth() - gl.M(10.0f)) - this.G;
            float measuredHeight = getMeasuredHeight() - gl.M(9.0f);
            RectF rectF = M;
            rectF.set(this.F + gl.M(10.0f), gl.M(9.0f), measuredWidth, measuredHeight);
            int i2 = this.I;
            Paint paint = this.H;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, gl.M(19.0f), gl.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = M;
            rectF.set(this.F + gl.M(1.0f), 0.0f, (getMeasuredWidth() - gl.M(1.0f)) - this.G, getMeasuredHeight());
            Rect rect = gl.Q;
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

    public void setOnButtonsTotalWidthChanged(tv1 tv1Var) {
        this.d = tv1Var;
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
        px[] pxVarArr;
        for (px pxVar : this.a) {
            if (pxVar != null) {
                ((qv1) pxVar.c).updateColors();
            }
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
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
            px[] pxVarArr = this.a;
            if (i2 < pxVarArr.length && pxVarArr[i2] != null && i3 == 1) {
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
