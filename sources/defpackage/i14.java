package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import java.util.HashMap;
public abstract class i14 extends q2a {
    public static final int[] e0 = {2131232136, 2131232128, 2131232130, 2131232127, 2131232138, 2131232132, 2131232133, 2131232129};
    public static final int[] f0 = {2131624100, 2131624095, 2131624097, 2131624094, 2131624101, 2131624098, 2131624099, 2131624096};
    public final f14 E;
    public final f14 F;
    public final h14 G;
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
    public fn r;
    public final ewb s;
    public final boolean w;
    public final f14 x;
    public final f14 y;

    public i14(Context context, ewb ewbVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        int i3;
        boolean z6;
        this.h = !djc.h(djc.t0).p();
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
        this.s = ewbVar;
        this.R = runnable;
        this.T = i;
        this.Q = i2;
        this.P = z5;
        b14 b14Var = new b14(this, context, z4, z5);
        this.b = b14Var;
        b14Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            f14 f14Var = new f14(this, context, 2131232137, false);
            this.x = f14Var;
            linearLayout.addView(f14Var);
            f14Var.setContentDescription(jh6.M0(2131754751, null));
        }
        if (i == 3) {
            i3 = 2131232136;
        } else {
            i3 = 2131232135;
        }
        i3 = i == 6 ? 2131231068 : i3;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            f14 f14Var2 = new f14(this, context, i3, false);
            this.y = f14Var2;
            linearLayout2.addView(f14Var2);
            f14Var2.setContentDescription(jh6.M0(2131746019, null));
            f14Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            f14 f14Var3 = new f14(this, context, 2131232131, false);
            this.E = f14Var3;
            linearLayout3.addView(f14Var3);
            f14Var3.setContentDescription(jh6.M0(2131751134, null));
            f14Var3.setAlpha(0.0f);
            f14Var3.a = 98352451L;
        }
        if (!z4) {
            for (int i4 = 0; i4 < 8; i4++) {
                int i5 = e0[i4];
                if (i4 == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                f14 f14Var4 = new f14(this, context, i5, z6);
                f14Var4.setContentDescription(f(i4));
                this.b.addView(f14Var4);
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            h14 h14Var = new h14(this, context);
            this.G = h14Var;
            linearLayout4.addView(h14Var);
            h14Var.h = 3552126;
        }
        this.I = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            f14 f14Var5 = new f14(this, context, 2131232769, true);
            this.F = f14Var5;
            linearLayout5.addView(f14Var5);
            f14Var5.setContentDescription(jh6.M0(2131745145, null));
            f14Var5.a = 1434631203L;
            f14Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return jh6.M0(2131751154, null);
            case 1:
                return jh6.M0(2131751153, null);
            case 2:
                return jh6.M0(2131751152, null);
            case 3:
                return jh6.M0(2131751151, null);
            case 4:
                return jh6.M0(2131751150, null);
            case 5:
                return jh6.M0(2131751149, null);
            case 6:
                return jh6.M0(2131751148, null);
            case 7:
                return jh6.M0(2131751147, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(m34 m34Var) {
        return m34Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return jwb.n0(this.s);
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
        f14 f14Var = this.x;
        if (f14Var != null) {
            i++;
        }
        if (!this.W || f14Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.M;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof h14) {
                h14 h14Var = (h14) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < h14Var.b.getChildCount()) {
                    View childAt2 = h14Var.b.getChildAt(i6);
                    if (childAt2 instanceof f14) {
                        f14 f14Var2 = (f14) childAt2;
                        if (i == i7) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        f14Var2.g(z5, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof f14) {
                    f14 f14Var3 = (f14) childAt;
                    if (i == i5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    f14Var3.g(z4, z2);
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
        h14 h14Var2 = this.G;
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
                this.J.setInterpolator(r63.h);
                this.J.start();
            } else {
                this.L = 1.0f;
                this.K = am.U1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (h14Var2 != null) {
                if (this.M != 1 && !this.h) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3 != h14Var2.n) {
                    h14Var2.n = z3;
                    if (!z3) {
                        h14Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = h14Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        float f4 = h14Var2.r;
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
                        h14Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new h02(h14Var2, (byte) 25));
                        h14Var2.c.setDuration(475L);
                        h14Var2.c.setInterpolator(r63.h);
                        h14Var2.c.start();
                    } else {
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        h14Var2.r = f3;
                        h14Var2.invalidate();
                        h14Var2.requestLayout();
                        h14Var2.c();
                        h14Var2.s.b.invalidate();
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
            if (h14Var2 != null && this.M == 1 && i >= 1 && i <= h14Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                h14Var2.b(am.M(i9 - 6), am.M(i9 + 24));
            }
            this.N = i;
        }
    }

    public final int k() {
        boolean z = this.P;
        ewb ewbVar = this.s;
        if (z) {
            return vo2.o(jwb.w0(jwb.Ll, ewbVar), 12);
        }
        int i = this.T;
        if (i != 5 && i != 7) {
            return jwb.r1(0.18f, jwb.w0(jwb.Ef, ewbVar));
        }
        return jwb.r1(0.09f, this.Q);
    }

    public final void l(boolean z) {
        int i;
        f14 f14Var = this.E;
        if (f14Var != null) {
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
                    f14Var.setVisibility(i);
                    if (z) {
                        f = 1.0f;
                    }
                    f14Var.setAlpha(f);
                } else {
                    f14Var.setVisibility(0);
                    ViewPropertyAnimator animate = f14Var.animate();
                    if (z) {
                        f = 1.0f;
                    }
                    animate.alpha(f).setDuration(200L).setInterpolator(r63.h).withEndAction(new cjc((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.a0 = false;
            }
        }
    }

    public final void m(boolean z) {
        f14 f14Var = this.y;
        if (f14Var == null) {
            return;
        }
        if (z) {
            f14Var.setBackground(new ql3(k()));
        } else {
            f14Var.setBackground(null);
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
            if (childAt instanceof h14) {
                h14 h14Var = (h14) childAt;
                int i3 = 0;
                while (i3 < h14Var.b.getChildCount()) {
                    h14Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) {
                        public final i14 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r3;
                            int i4 = i2;
                            i14 i14Var = this.b;
                            switch (b) {
                                case 0:
                                    i14Var.h(i4);
                                    return;
                                default:
                                    i14Var.h(i4);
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
                    public final i14 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r3;
                        int i4 = i2;
                        i14 i14Var = this.b;
                        switch (b) {
                            case 0:
                                i14Var.h(i4);
                                return;
                            default:
                                i14Var.h(i4);
                                return;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        f14 f14Var = this.F;
        if (f14Var != null) {
            f14Var.setOnClickListener(new jh3(this, (byte) 7));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(am.M(this.d0), 0, am.M(11.0f), 0);
        super.onMeasure(i, i2);
    }

    public final void p(java.util.ArrayList r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i14.p(java.util.ArrayList):void");
    }

    public void setAnimatedEmojiCacheType(int i) {
        this.S = i;
    }

    public void setPaddingLeft(float f) {
        this.d0 = f;
    }

    public void e() {
    }

    public void i(f14 f14Var) {
    }
}
