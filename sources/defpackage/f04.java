package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import java.util.HashMap;
public abstract class f04 extends wz9 {
    public static final int[] e0 = {2131232134, 2131232126, 2131232128, 2131232125, 2131232136, 2131232130, 2131232131, 2131232127};
    public static final int[] f0 = {2131624099, 2131624094, 2131624096, 2131624093, 2131624100, 2131624097, 2131624098, 2131624095};
    public final c04 E;
    public final c04 F;
    public final e04 G;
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
    public lm r;
    public final atb s;
    public final boolean w;
    public final c04 x;
    public final c04 y;

    public f04(Context context, atb atbVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        int i3;
        boolean z6;
        this.h = !dgc.h(dgc.t0).p();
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
        this.s = atbVar;
        this.R = runnable;
        this.T = i;
        this.Q = i2;
        this.P = z5;
        yz3 yz3Var = new yz3(this, context, z4, z5);
        this.b = yz3Var;
        yz3Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            c04 c04Var = new c04(this, context, 2131232135, false);
            this.x = c04Var;
            linearLayout.addView(c04Var);
            c04Var.setContentDescription(ue6.M0(2131754751, null));
        }
        if (i == 3) {
            i3 = 2131232134;
        } else {
            i3 = 2131232133;
        }
        i3 = i == 6 ? 2131231068 : i3;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            c04 c04Var2 = new c04(this, context, i3, false);
            this.y = c04Var2;
            linearLayout2.addView(c04Var2);
            c04Var2.setContentDescription(ue6.M0(2131746075, null));
            c04Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            c04 c04Var3 = new c04(this, context, 2131232129, false);
            this.E = c04Var3;
            linearLayout3.addView(c04Var3);
            c04Var3.setContentDescription(ue6.M0(2131751132, null));
            c04Var3.setAlpha(0.0f);
            c04Var3.a = 98352451L;
        }
        if (!z4) {
            for (int i4 = 0; i4 < 8; i4++) {
                int i5 = e0[i4];
                if (i4 == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                c04 c04Var4 = new c04(this, context, i5, z6);
                c04Var4.setContentDescription(f(i4));
                this.b.addView(c04Var4);
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            e04 e04Var = new e04(this, context);
            this.G = e04Var;
            linearLayout4.addView(e04Var);
            e04Var.h = 3552126;
        }
        this.I = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            c04 c04Var5 = new c04(this, context, 2131232762, true);
            this.F = c04Var5;
            linearLayout5.addView(c04Var5);
            c04Var5.setContentDescription(ue6.M0(2131745210, null));
            c04Var5.a = 1434631203L;
            c04Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return ue6.M0(2131751152, null);
            case 1:
                return ue6.M0(2131751151, null);
            case 2:
                return ue6.M0(2131751150, null);
            case 3:
                return ue6.M0(2131751149, null);
            case 4:
                return ue6.M0(2131751148, null);
            case 5:
                return ue6.M0(2131751147, null);
            case 6:
                return ue6.M0(2131751146, null);
            case 7:
                return ue6.M0(2131751145, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(k24 k24Var) {
        return k24Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return etb.n0(this.s);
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
        c04 c04Var = this.x;
        if (c04Var != null) {
            i++;
        }
        if (!this.W || c04Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.M;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof e04) {
                e04 e04Var = (e04) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < e04Var.b.getChildCount()) {
                    View childAt2 = e04Var.b.getChildAt(i6);
                    if (childAt2 instanceof c04) {
                        c04 c04Var2 = (c04) childAt2;
                        if (i == i7) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        c04Var2.g(z5, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof c04) {
                    c04 c04Var3 = (c04) childAt;
                    if (i == i5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    c04Var3.g(z4, z2);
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
        e04 e04Var2 = this.G;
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
                ofFloat.addUpdateListener(new vy1(this, f, f2, (byte) 2));
                this.J.setDuration(350L);
                this.J.setInterpolator(q53.h);
                this.J.start();
            } else {
                this.L = 1.0f;
                this.K = gl.S1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (e04Var2 != null) {
                if (this.M != 1 && !this.h) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3 != e04Var2.n) {
                    e04Var2.n = z3;
                    if (!z3) {
                        e04Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = e04Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        float f4 = e04Var2.r;
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
                        e04Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new ts1(e04Var2, (byte) 26));
                        e04Var2.c.setDuration(475L);
                        e04Var2.c.setInterpolator(q53.h);
                        e04Var2.c.start();
                    } else {
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        e04Var2.r = f3;
                        e04Var2.invalidate();
                        e04Var2.requestLayout();
                        e04Var2.c();
                        e04Var2.s.b.invalidate();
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
            if (e04Var2 != null && this.M == 1 && i >= 1 && i <= e04Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                e04Var2.b(gl.M(i9 - 6), gl.M(i9 + 24));
            }
            this.N = i;
        }
    }

    public final int k() {
        boolean z = this.P;
        atb atbVar = this.s;
        if (z) {
            return yn2.o(etb.v0(etb.Nl, atbVar), 12);
        }
        int i = this.T;
        if (i != 5 && i != 7) {
            return etb.p1(0.18f, etb.v0(etb.Ef, atbVar));
        }
        return etb.p1(0.09f, this.Q);
    }

    public final void l(boolean z) {
        int i;
        c04 c04Var = this.E;
        if (c04Var != null) {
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
                    c04Var.setVisibility(i);
                    if (z) {
                        f = 1.0f;
                    }
                    c04Var.setAlpha(f);
                } else {
                    c04Var.setVisibility(0);
                    ViewPropertyAnimator animate = c04Var.animate();
                    if (z) {
                        f = 1.0f;
                    }
                    animate.alpha(f).setDuration(200L).setInterpolator(q53.h).withEndAction(new cgc((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.a0 = false;
            }
        }
    }

    public final void m(boolean z) {
        c04 c04Var = this.y;
        if (c04Var == null) {
            return;
        }
        if (z) {
            c04Var.setBackground(new ok3(k()));
        } else {
            c04Var.setBackground(null);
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
            if (childAt instanceof e04) {
                e04 e04Var = (e04) childAt;
                int i3 = 0;
                while (i3 < e04Var.b.getChildCount()) {
                    e04Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) {
                        public final f04 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r3;
                            int i4 = i2;
                            f04 f04Var = this.b;
                            switch (b) {
                                case 0:
                                    f04Var.h(i4);
                                    return;
                                default:
                                    f04Var.h(i4);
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
                    public final f04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r3;
                        int i4 = i2;
                        f04 f04Var = this.b;
                        switch (b) {
                            case 0:
                                f04Var.h(i4);
                                return;
                            default:
                                f04Var.h(i4);
                                return;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        c04 c04Var = this.F;
        if (c04Var != null) {
            c04Var.setOnClickListener(new ri3(this, (byte) 6));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(gl.M(this.d0), 0, gl.M(11.0f), 0);
        super.onMeasure(i, i2);
    }

    public final void p(java.util.ArrayList r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f04.p(java.util.ArrayList):void");
    }

    public void setAnimatedEmojiCacheType(int i) {
        this.S = i;
    }

    public void setPaddingLeft(float f) {
        this.d0 = f;
    }

    public void e() {
    }

    public void i(c04 c04Var) {
    }
}
