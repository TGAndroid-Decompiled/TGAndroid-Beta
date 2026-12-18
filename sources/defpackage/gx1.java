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
public class gx1 extends FrameLayout implements df4, c6c {
    public static final int[] M = {2131232368, 2131231512, 2131231514, 2131232196, 2131232196};
    public static final int[] N = {0};
    public static final int[] O = {1, 2, 3, 4};
    public static final RectF P = new RectF();
    public float H;
    public float I;
    public float J;
    public final Paint K;
    public int L;
    public final ty[] a;
    public final View.OnClickListener[] b;
    public final jn1[] c;
    public fx1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final f6c h;
    public final jn0 n;
    public final zm0 r;
    public boolean s;
    public hn0 w;
    public final fo0 x;
    public final fo0 y;

    public gx1(Context context, f6c f6cVar, zm0 zm0Var, jn0 jn0Var) {
        super(context);
        this.a = new ty[5];
        this.b = new View.OnClickListener[5];
        this.c = new jn1[5];
        this.f = new HashSet();
        i83 i83Var = i83.h;
        this.x = new fo0(99, this, i83Var, 320L, false);
        this.y = new fo0(100, this, i83Var, 320L, false);
        this.K = new Paint(1);
        this.L = 0;
        this.n = jn0Var;
        this.r = zm0Var;
        this.h = f6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        tj tjVar = t2d.a;
        frameLayout.setOutlineProvider(new r2d(0, cm.M(22.0f)));
        addView(frameLayout, zdf.e(-1, 44, 16));
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
            ty[] tyVarArr = this.a;
            if (i2 < tyVarArr.length && tyVarArr[i2] != null && i3 == 1) {
                b(true);
                a();
                invalidate();
            }
        }
    }

    public final void a() {
        int[] iArr;
        View childAt;
        int i;
        float f = 0.0f;
        this.I = 0.0f;
        this.J = 0.0f;
        ty[] tyVarArr = this.a;
        for (ty tyVar : tyVarArr) {
            if (tyVar != null) {
                cx1 cx1Var = (cx1) tyVar.c;
                float f2 = ((fo0) tyVar.d).e * this.H;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                cx1Var.setVisibility(i);
                cx1Var.setAlpha(f2);
                cx1Var.setScaleX(cm.U1(0.4f, 1.0f, f2));
                cx1Var.setScaleY(cm.U1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = N;
        ty tyVar2 = tyVarArr[iArr2[0]];
        if (tyVar2 != null) {
            float M2 = ((fo0) tyVar2.d).e * cm.M(54.0f);
            ((cx1) tyVar2.c).setTranslationX(cm.M(1.0f) + this.I);
            this.I += M2;
        }
        int i2 = 0;
        while (true) {
            iArr = O;
            if (i2 >= 4) {
                break;
            }
            ty tyVar3 = tyVarArr[iArr[i2]];
            if (tyVar3 != null) {
                cx1 cx1Var2 = (cx1) tyVar3.c;
                float M3 = ((fo0) tyVar3.d).e * cm.M(54.0f);
                cx1Var2.setTranslationX(((getMeasuredWidth() - cx1Var2.getMeasuredWidth()) - cm.M(1.0f)) - this.J);
                this.J += M3;
            }
            i2++;
        }
        if (this.H < 1.0f) {
            ty tyVar4 = tyVarArr[iArr2[0]];
            if (tyVar4 != null) {
                cx1 cx1Var3 = (cx1) tyVar4.c;
                cx1Var3.setTranslationX(cx1Var3.getTranslationX() - ((1.0f - this.H) * this.I));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                ty tyVar5 = tyVarArr[iArr[i3]];
                if (tyVar5 != null) {
                    cx1 cx1Var4 = (cx1) tyVar5.c;
                    cx1Var4.setTranslationX(((1.0f - this.H) * this.J) + cx1Var4.getTranslationX());
                }
            }
            float f3 = this.I;
            float f4 = this.H;
            this.I = f3 * f4;
            this.J *= f4;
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
            this.I = cm.U1(this.I, measuredWidth - cm.M(3.33f), f5);
            this.J = cm.U1(this.J, (getMeasuredWidth() - f) - cm.M(17.66f), f5);
        }
        fx1 fx1Var = this.d;
        if (fx1Var != null) {
            float f6 = this.I;
            float f7 = this.J;
            dd2 dd2Var = ((jn1) fx1Var).b.X;
            dd2Var.J = f6;
            dd2Var.K = f7;
            dd2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = cm.M(7.0f);
        int M3 = cm.M(7.0f);
        int i = N[0];
        ty[] tyVarArr = this.a;
        ty tyVar = tyVarArr[i];
        if (tyVar != null) {
            M2 += Math.round(((fo0) tyVar.d).e * cm.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            ty tyVar2 = tyVarArr[O[i2]];
            if (tyVar2 != null) {
                M3 = Math.round(((fo0) tyVar2.d).e * cm.M(54.0f)) + M3;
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
            ty[] tyVarArr = this.a;
            if (i < tyVarArr.length) {
                if (tyVarArr[i] == null) {
                    if (z) {
                        fo0 fo0Var = new fo0((i << 16) | 1, this, i83.h, 300L, false);
                        cx1 d = cx1.d(getContext(), this.n, this.r, this.h, M[i], 48);
                        if (i == 1) {
                            d.setContentDescription(on6.M0(2131746343, null));
                        } else if (i == 2) {
                            d.setContentDescription(on6.M0(2131752301, null));
                        } else if (i == 0) {
                            d.setContentDescription(on6.M0(2131745440, null));
                        } else if (i == 3) {
                            d.setContentDescription(on6.M0(2131752855, null));
                        }
                        nkf.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new lb(this, i, (byte) 1));
                        addView(d, zdf.c(56.0f, 56));
                        tyVarArr[i] = new ty(d, fo0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((fo0) tyVarArr[i].d).a(z, z2);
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
        int i = (int) (this.H * 255.0f * this.x.e);
        if (i > 0 && !this.s) {
            float measuredWidth = (getMeasuredWidth() - cm.M(10.0f)) - this.J;
            float measuredHeight = getMeasuredHeight() - cm.M(9.0f);
            RectF rectF = P;
            rectF.set(this.I + cm.M(10.0f), cm.M(9.0f), measuredWidth, measuredHeight);
            int i2 = this.L;
            Paint paint = this.K;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, cm.M(19.0f), cm.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = P;
            rectF.set(this.I + cm.M(1.0f), 0.0f, (getMeasuredWidth() - cm.M(1.0f)) - this.J, getMeasuredHeight());
            Rect rect = cm.Q;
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
        this.L = i;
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

    public void setOnButtonsTotalWidthChanged(fx1 fx1Var) {
        this.d = fx1Var;
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.H != f) {
            this.H = f;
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
        ty[] tyVarArr;
        for (ty tyVar : this.a) {
            if (tyVar != null) {
                ((cx1) tyVar.c).updateColors();
            }
        }
    }

    @Override
    public final void z0(float f, int i) {
        ty tyVar;
        pr5 pr5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            ty[] tyVarArr = this.a;
            if (i2 < tyVarArr.length && (tyVar = tyVarArr[i2]) != null && i3 == 1 && ((fo0) tyVar.d).f) {
                jn1 jn1Var = this.c[i2];
                if (jn1Var != null) {
                    final cx1 cx1Var = (cx1) tyVar.c;
                    boolean z = tyVar.b;
                    byte b = jn1Var.a;
                    final zw1 zw1Var = jn1Var.b;
                    switch (b) {
                        case 27:
                            if (zw1Var.b1 == null && !z && (((pr5Var = zw1Var.d1) == null || !pr5Var.c0) && rr5.h.c())) {
                                cm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        cx1 cx1Var2 = cx1Var;
                                        zw1 zw1Var2 = zw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (zw1Var2.getParentActivity() != null) {
                                                    float f2 = zw1Var2.w.f(2).d / cm.p;
                                                    float width = ((cx1Var2.getWidth() / 2.0f) + (zw1Var2.p1.getWidth() - (cx1Var2.getX() + cx1Var2.getWidth()))) / cm.p;
                                                    pr5 pr5Var2 = new pr5(zw1Var2.getParentActivity(), 3);
                                                    zw1Var2.b1 = pr5Var2;
                                                    pr5Var2.setPadding(cm.M(7.33f), 0, cm.M(7.33f), 0);
                                                    zw1Var2.b1.l(zw1Var2.O, null);
                                                    zw1Var2.b1.r(false);
                                                    zw1Var2.b1.v(on6.M0(2131750176, null));
                                                    zw1Var2.b1.p(1.0f, (-width) + 7.33f);
                                                    zw1Var2.p1.addView(zw1Var2.b1, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    pr5 pr5Var3 = zw1Var2.b1;
                                                    pr5Var3.u0 = new ko1(zw1Var2, (byte) 19);
                                                    pr5Var3.x();
                                                    rr5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (zw1Var2.getParentActivity() != null) {
                                                    float f3 = zw1Var2.w.f(2).d / cm.p;
                                                    float width2 = ((cx1Var2.getWidth() / 2.0f) + (zw1Var2.p1.getWidth() - (cx1Var2.getX() + cx1Var2.getWidth()))) / cm.p;
                                                    pr5 pr5Var4 = new pr5(zw1Var2.getParentActivity(), 3);
                                                    zw1Var2.d1 = pr5Var4;
                                                    pr5Var4.setPadding(cm.M(7.33f), 0, cm.M(7.33f), 0);
                                                    zw1Var2.d1.l(zw1Var2.O, null);
                                                    zw1Var2.d1.r(false);
                                                    pr5 pr5Var5 = zw1Var2.d1;
                                                    String M0 = on6.M0(2131743944, null);
                                                    if (pr5Var5.getMeasuredWidth() < 0) {
                                                        pr5Var5.K = M0;
                                                    } else {
                                                        pr5Var5.L.t(M0, !on6.a0, true);
                                                    }
                                                    zw1Var2.d1.p(1.0f, (-width2) + 7.33f);
                                                    zw1Var2.p1.addView(zw1Var2.d1, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    pr5 pr5Var6 = zw1Var2.d1;
                                                    pr5Var6.u0 = new ko1(zw1Var2, (byte) 28);
                                                    pr5Var6.x();
                                                    rr5.f.b();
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
                            if (zw1Var.d1 == null && !z && rr5.f.c()) {
                                cm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        cx1 cx1Var2 = cx1Var;
                                        zw1 zw1Var2 = zw1Var;
                                        switch (b2) {
                                            case 0:
                                                if (zw1Var2.getParentActivity() != null) {
                                                    float f2 = zw1Var2.w.f(2).d / cm.p;
                                                    float width = ((cx1Var2.getWidth() / 2.0f) + (zw1Var2.p1.getWidth() - (cx1Var2.getX() + cx1Var2.getWidth()))) / cm.p;
                                                    pr5 pr5Var2 = new pr5(zw1Var2.getParentActivity(), 3);
                                                    zw1Var2.b1 = pr5Var2;
                                                    pr5Var2.setPadding(cm.M(7.33f), 0, cm.M(7.33f), 0);
                                                    zw1Var2.b1.l(zw1Var2.O, null);
                                                    zw1Var2.b1.r(false);
                                                    zw1Var2.b1.v(on6.M0(2131750176, null));
                                                    zw1Var2.b1.p(1.0f, (-width) + 7.33f);
                                                    zw1Var2.p1.addView(zw1Var2.b1, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    pr5 pr5Var3 = zw1Var2.b1;
                                                    pr5Var3.u0 = new ko1(zw1Var2, (byte) 19);
                                                    pr5Var3.x();
                                                    rr5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (zw1Var2.getParentActivity() != null) {
                                                    float f3 = zw1Var2.w.f(2).d / cm.p;
                                                    float width2 = ((cx1Var2.getWidth() / 2.0f) + (zw1Var2.p1.getWidth() - (cx1Var2.getX() + cx1Var2.getWidth()))) / cm.p;
                                                    pr5 pr5Var4 = new pr5(zw1Var2.getParentActivity(), 3);
                                                    zw1Var2.d1 = pr5Var4;
                                                    pr5Var4.setPadding(cm.M(7.33f), 0, cm.M(7.33f), 0);
                                                    zw1Var2.d1.l(zw1Var2.O, null);
                                                    zw1Var2.d1.r(false);
                                                    pr5 pr5Var5 = zw1Var2.d1;
                                                    String M0 = on6.M0(2131743944, null);
                                                    if (pr5Var5.getMeasuredWidth() < 0) {
                                                        pr5Var5.K = M0;
                                                    } else {
                                                        pr5Var5.L.t(M0, !on6.a0, true);
                                                    }
                                                    zw1Var2.d1.p(1.0f, (-width2) + 7.33f);
                                                    zw1Var2.p1.addView(zw1Var2.d1, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    pr5 pr5Var6 = zw1Var2.d1;
                                                    pr5Var6.u0 = new ko1(zw1Var2, (byte) 28);
                                                    pr5Var6.x();
                                                    rr5.f.b();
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
                tyVar.b = true;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
