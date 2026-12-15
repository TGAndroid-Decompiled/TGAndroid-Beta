package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import java.util.HashMap;
public abstract class v14 extends w3a {
    public static final int[] e0 = {2131232136, 2131232128, 2131232130, 2131232127, 2131232138, 2131232132, 2131232133, 2131232129};
    public static final int[] f0 = {2131624100, 2131624095, 2131624097, 2131624094, 2131624101, 2131624098, 2131624099, 2131624096};
    public final s14 E;
    public final s14 F;
    public final u14 G;
    public final HashMap H;
    public final int I;
    public ValueAnimator J;
    public float K;
    public float L;
    public int M;
    public int N;
    public boolean O;
    public final boolean P;
    public final int Q;
    public final Runnable R;
    public int S;
    public final int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public float d0;
    public final boolean h;
    public boolean n;
    public gn r;
    public final rxb s;
    public final boolean w;
    public final s14 x;
    public final s14 y;

    public v14(Context context, rxb rxbVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        int i3;
        boolean z6;
        this.h = !wkc.h(wkc.t0).p();
        this.n = true;
        this.H = new HashMap();
        this.K = 0.0f;
        this.L = 0.0f;
        this.M = 0;
        this.N = 0;
        this.O = true;
        this.S = 6;
        this.U = true;
        this.V = true;
        this.W = true;
        this.a0 = true;
        this.b0 = false;
        this.c0 = true;
        this.d0 = 11.0f;
        this.w = z4;
        this.s = rxbVar;
        this.R = runnable;
        this.T = i;
        this.Q = i2;
        this.P = z5;
        o14 o14Var = new o14(this, context, z4, z5);
        this.b = o14Var;
        o14Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            s14 s14Var = new s14(this, context, 2131232137, false);
            this.x = s14Var;
            linearLayout.addView(s14Var);
            s14Var.setContentDescription(fi6.M0(2131754751, null));
        }
        if (i == 3) {
            i3 = 2131232136;
        } else {
            i3 = 2131232135;
        }
        i3 = i == 6 ? 2131231068 : i3;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            s14 s14Var2 = new s14(this, context, i3, false);
            this.y = s14Var2;
            linearLayout2.addView(s14Var2);
            s14Var2.setContentDescription(fi6.M0(2131746003, null));
            s14Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            s14 s14Var3 = new s14(this, context, 2131232131, false);
            this.E = s14Var3;
            linearLayout3.addView(s14Var3);
            s14Var3.setContentDescription(fi6.M0(2131751134, null));
            s14Var3.setAlpha(0.0f);
            s14Var3.a = 98352451L;
        }
        if (!z4) {
            for (int i4 = 0; i4 < 8; i4++) {
                int i5 = e0[i4];
                if (i4 == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                s14 s14Var4 = new s14(this, context, i5, z6);
                s14Var4.setContentDescription(f(i4));
                this.b.addView(s14Var4);
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            u14 u14Var = new u14(this, context);
            this.G = u14Var;
            linearLayout4.addView(u14Var);
            u14Var.h = 3552126;
        }
        this.I = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            s14 s14Var5 = new s14(this, context, 2131232769, true);
            this.F = s14Var5;
            linearLayout5.addView(s14Var5);
            s14Var5.setContentDescription(fi6.M0(2131745129, null));
            s14Var5.a = 1434631203L;
            s14Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return fi6.M0(2131751154, null);
            case 1:
                return fi6.M0(2131751153, null);
            case 2:
                return fi6.M0(2131751152, null);
            case 3:
                return fi6.M0(2131751151, null);
            case 4:
                return fi6.M0(2131751150, null);
            case 5:
                return fi6.M0(2131751149, null);
            case 6:
                return fi6.M0(2131751148, null);
            case 7:
                return fi6.M0(2131751147, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(a44 a44Var) {
        return a44Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return vxb.l0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        if (z && !this.c0) {
            z2 = true;
        } else {
            z2 = false;
        }
        s14 s14Var = this.x;
        if (s14Var != null) {
            i++;
        }
        if (!this.W || s14Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.M;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof u14) {
                u14 u14Var = (u14) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < u14Var.b.getChildCount()) {
                    View childAt2 = u14Var.b.getChildAt(i6);
                    if (childAt2 instanceof s14) {
                        s14 s14Var2 = (s14) childAt2;
                        if (i == i7) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        s14Var2.g(z5, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof s14) {
                    s14 s14Var3 = (s14) childAt;
                    if (i == i5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    s14Var3.g(z4, z2);
                }
                i2 = i5;
            }
            if (i >= i5 && i <= i2) {
                this.M = i4;
            }
            i4++;
            i5 = i2 + 1;
        }
        int i8 = this.M;
        u14 u14Var2 = this.G;
        if (i3 != i8) {
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = this.K;
            float f2 = this.M;
            float f3 = 1.0f;
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.J = ofFloat;
                ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 2));
                this.J.setDuration(350L);
                this.J.setInterpolator(f73.h);
                this.J.start();
            } else {
                this.L = 1.0f;
                this.K = bm.U1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (u14Var2 != null) {
                if (this.M != 1 && !this.h) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3 != u14Var2.n) {
                    u14Var2.n = z3;
                    if (!z3) {
                        u14Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = u14Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        float f4 = u14Var2.r;
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
                        u14Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new h02(u14Var2, (byte) 25));
                        u14Var2.c.setDuration(475L);
                        u14Var2.c.setInterpolator(f73.h);
                        u14Var2.c.start();
                    } else {
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        u14Var2.r = f3;
                        u14Var2.invalidate();
                        u14Var2.requestLayout();
                        u14Var2.c();
                        u14Var2.s.b.invalidate();
                    }
                }
            }
            View childAt3 = this.b.getChildAt(this.M);
            if (this.M >= 2) {
                b(childAt3.getLeft(), childAt3.getRight());
            } else {
                a(0);
            }
        }
        if (this.N != i) {
            if (u14Var2 != null && this.M == 1 && i >= 1 && i <= u14Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                u14Var2.b(bm.M(i9 - 6), bm.M(i9 + 24));
            }
            this.N = i;
        }
    }

    public final int k() {
        boolean z = this.P;
        rxb rxbVar = this.s;
        if (z) {
            return hp2.o(vxb.u0(vxb.Fl, rxbVar), 12);
        }
        int i = this.T;
        if (i != 5 && i != 7) {
            return vxb.p1(0.18f, vxb.u0(vxb.yf, rxbVar));
        }
        return vxb.p1(0.09f, this.Q);
    }

    public final void l(boolean z) {
        int i;
        s14 s14Var = this.E;
        if (s14Var != null) {
            boolean z2 = this.a0;
            if (z2 || this.b0 != z) {
                this.b0 = z;
                float f = 0.0f;
                if (z2) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    s14Var.setVisibility(i);
                    if (z) {
                        f = 1.0f;
                    }
                    s14Var.setAlpha(f);
                } else {
                    s14Var.setVisibility(0);
                    ViewPropertyAnimator animate = s14Var.animate();
                    if (z) {
                        f = 1.0f;
                    }
                    animate.alpha(f).setDuration(200L).setInterpolator(f73.h).withEndAction(new vkc((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.a0 = false;
            }
        }
    }

    public final void m(boolean z) {
        s14 s14Var = this.y;
        if (s14Var == null) {
            return;
        }
        if (z) {
            s14Var.setBackground(new dm3(k()));
        } else {
            s14Var.setBackground(null);
        }
    }

    public final void n(boolean z) {
        this.n = z;
        this.b.invalidate();
    }

    public final void o() {
        int i = 0;
        final int i2 = 0;
        while (i < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof u14) {
                u14 u14Var = (u14) childAt;
                int i3 = 0;
                while (i3 < u14Var.b.getChildCount()) {
                    u14Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) {
                        public final v14 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r3;
                            int i4 = i2;
                            v14 v14Var = this.b;
                            switch (b) {
                                case 0:
                                    v14Var.h(i4);
                                    return;
                                default:
                                    v14Var.h(i4);
                                    return;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) {
                    public final v14 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r3;
                        int i4 = i2;
                        v14 v14Var = this.b;
                        switch (b) {
                            case 0:
                                v14Var.h(i4);
                                return;
                            default:
                                v14Var.h(i4);
                                return;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        s14 s14Var = this.F;
        if (s14Var != null) {
            s14Var.setOnClickListener(new vh3(this, (byte) 7));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(bm.M(this.d0), 0, bm.M(11.0f), 0);
        super.onMeasure(i, i2);
    }

    public final void p(java.util.ArrayList r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v14.p(java.util.ArrayList):void");
    }

    public void setAnimatedEmojiCacheType(int i) {
        this.S = i;
    }

    public void setPaddingLeft(float f) {
        this.d0 = f;
    }

    public void e() {
    }

    public void i(s14 s14Var) {
    }
}
