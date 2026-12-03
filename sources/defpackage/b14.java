package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import java.util.HashMap;
public abstract class b14 extends m0a {
    public static final int[] e0 = {2131232134, 2131232126, 2131232128, 2131232125, 2131232136, 2131232130, 2131232131, 2131232127};
    public static final int[] f0 = {2131624099, 2131624094, 2131624096, 2131624093, 2131624100, 2131624097, 2131624098, 2131624095};
    public final y04 E;
    public final y04 F;
    public final a14 G;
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
    public um r;
    public final stb s;
    public final boolean w;
    public final y04 x;
    public final y04 y;

    public b14(Context context, stb stbVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        int i3;
        boolean z6;
        this.h = !ygc.h(ygc.t0).p();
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
        this.s = stbVar;
        this.R = runnable;
        this.T = i;
        this.Q = i2;
        this.P = z5;
        u04 u04Var = new u04(this, context, z4, z5);
        this.b = u04Var;
        u04Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            y04 y04Var = new y04(this, context, 2131232135, false);
            this.x = y04Var;
            linearLayout.addView(y04Var);
            y04Var.setContentDescription(qf6.M0(2131754751, null));
        }
        if (i == 3) {
            i3 = 2131232134;
        } else {
            i3 = 2131232133;
        }
        i3 = i == 6 ? 2131231068 : i3;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            y04 y04Var2 = new y04(this, context, i3, false);
            this.y = y04Var2;
            linearLayout2.addView(y04Var2);
            y04Var2.setContentDescription(qf6.M0(2131746075, null));
            y04Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            y04 y04Var3 = new y04(this, context, 2131232129, false);
            this.E = y04Var3;
            linearLayout3.addView(y04Var3);
            y04Var3.setContentDescription(qf6.M0(2131751132, null));
            y04Var3.setAlpha(0.0f);
            y04Var3.a = 98352451L;
        }
        if (!z4) {
            for (int i4 = 0; i4 < 8; i4++) {
                int i5 = e0[i4];
                if (i4 == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                y04 y04Var4 = new y04(this, context, i5, z6);
                y04Var4.setContentDescription(f(i4));
                this.b.addView(y04Var4);
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            a14 a14Var = new a14(this, context);
            this.G = a14Var;
            linearLayout4.addView(a14Var);
            a14Var.h = 3552126;
        }
        this.I = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            y04 y04Var5 = new y04(this, context, 2131232762, true);
            this.F = y04Var5;
            linearLayout5.addView(y04Var5);
            y04Var5.setContentDescription(qf6.M0(2131745207, null));
            y04Var5.a = 1434631203L;
            y04Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return qf6.M0(2131751152, null);
            case 1:
                return qf6.M0(2131751151, null);
            case 2:
                return qf6.M0(2131751150, null);
            case 3:
                return qf6.M0(2131751149, null);
            case 4:
                return qf6.M0(2131751148, null);
            case 5:
                return qf6.M0(2131751147, null);
            case 6:
                return qf6.M0(2131751146, null);
            case 7:
                return qf6.M0(2131751145, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(g34 g34Var) {
        return g34Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return wtb.n0(this.s);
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
        y04 y04Var = this.x;
        if (y04Var != null) {
            i++;
        }
        if (!this.W || y04Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.M;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof a14) {
                a14 a14Var = (a14) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < a14Var.b.getChildCount()) {
                    View childAt2 = a14Var.b.getChildAt(i6);
                    if (childAt2 instanceof y04) {
                        y04 y04Var2 = (y04) childAt2;
                        if (i == i7) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        y04Var2.g(z5, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof y04) {
                    y04 y04Var3 = (y04) childAt;
                    if (i == i5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    y04Var3.g(z4, z2);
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
        a14 a14Var2 = this.G;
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
                ofFloat.addUpdateListener(new jz1(this, f, f2, (byte) 2));
                this.J.setDuration(350L);
                this.J.setInterpolator(k63.h);
                this.J.start();
            } else {
                this.L = 1.0f;
                this.K = pl.T1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (a14Var2 != null) {
                if (this.M != 1 && !this.h) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3 != a14Var2.n) {
                    a14Var2.n = z3;
                    if (!z3) {
                        a14Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = a14Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        float f4 = a14Var2.r;
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
                        a14Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new ht1(a14Var2, (byte) 26));
                        a14Var2.c.setDuration(475L);
                        a14Var2.c.setInterpolator(k63.h);
                        a14Var2.c.start();
                    } else {
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        a14Var2.r = f3;
                        a14Var2.invalidate();
                        a14Var2.requestLayout();
                        a14Var2.c();
                        a14Var2.s.b.invalidate();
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
            if (a14Var2 != null && this.M == 1 && i >= 1 && i <= a14Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                a14Var2.b(pl.M(i9 - 6), pl.M(i9 + 24));
            }
            this.N = i;
        }
    }

    public final int k() {
        boolean z = this.P;
        stb stbVar = this.s;
        if (z) {
            return mo2.o(wtb.v0(wtb.Nl, stbVar), 12);
        }
        int i = this.T;
        if (i != 5 && i != 7) {
            return wtb.p1(0.18f, wtb.v0(wtb.Ef, stbVar));
        }
        return wtb.p1(0.09f, this.Q);
    }

    public final void l(boolean z) {
        int i;
        y04 y04Var = this.E;
        if (y04Var != null) {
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
                    y04Var.setVisibility(i);
                    if (z) {
                        f = 1.0f;
                    }
                    y04Var.setAlpha(f);
                } else {
                    y04Var.setVisibility(0);
                    ViewPropertyAnimator animate = y04Var.animate();
                    if (z) {
                        f = 1.0f;
                    }
                    animate.alpha(f).setDuration(200L).setInterpolator(k63.h).withEndAction(new xgc((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.a0 = false;
            }
        }
    }

    public final void m(boolean z) {
        y04 y04Var = this.y;
        if (y04Var == null) {
            return;
        }
        if (z) {
            y04Var.setBackground(new il3(k()));
        } else {
            y04Var.setBackground(null);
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
            if (childAt instanceof a14) {
                a14 a14Var = (a14) childAt;
                int i3 = 0;
                while (i3 < a14Var.b.getChildCount()) {
                    a14Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) {
                        public final b14 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r3;
                            int i4 = i2;
                            b14 b14Var = this.b;
                            switch (b) {
                                case 0:
                                    b14Var.h(i4);
                                    return;
                                default:
                                    b14Var.h(i4);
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
                    public final b14 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r3;
                        int i4 = i2;
                        b14 b14Var = this.b;
                        switch (b) {
                            case 0:
                                b14Var.h(i4);
                                return;
                            default:
                                b14Var.h(i4);
                                return;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        y04 y04Var = this.F;
        if (y04Var != null) {
            y04Var.setOnClickListener(new lj3(this, (byte) 6));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(pl.M(this.d0), 0, pl.M(11.0f), 0);
        super.onMeasure(i, i2);
    }

    public final void p(java.util.ArrayList r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b14.p(java.util.ArrayList):void");
    }

    public void setAnimatedEmojiCacheType(int i) {
        this.S = i;
    }

    public void setPaddingLeft(float f) {
        this.d0 = f;
    }

    public void e() {
    }

    public void i(y04 y04Var) {
    }
}
