package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import java.util.HashMap;
public abstract class t44 extends sba {
    public static final int[] h0 = {2131232140, 2131232132, 2131232134, 2131232131, 2131232142, 2131232136, 2131232137, 2131232133};
    public static final int[] i0 = {2131624116, 2131624111, 2131624113, 2131624110, 2131624117, 2131624114, 2131624115, 2131624112};
    public final q44 H;
    public final q44 I;
    public final s44 J;
    public final HashMap K;
    public final int L;
    public ValueAnimator M;
    public float N;
    public float O;
    public int P;
    public int Q;
    public boolean R;
    public final boolean S;
    public final int T;
    public final Runnable U;
    public int V;
    public final int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public float g0;
    public final boolean h;
    public boolean n;
    public hn r;
    public final f6c s;
    public final boolean w;
    public final q44 x;
    public final q44 y;

    public t44(Context context, f6c f6cVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        int i3;
        boolean z6;
        this.h = !ztc.h(ztc.w0).p();
        this.n = true;
        this.K = new HashMap();
        this.N = 0.0f;
        this.O = 0.0f;
        this.P = 0;
        this.Q = 0;
        this.R = true;
        this.V = 6;
        this.a0 = true;
        this.b0 = true;
        this.c0 = true;
        this.d0 = true;
        this.e0 = false;
        this.f0 = true;
        this.g0 = 11.0f;
        this.w = z4;
        this.s = f6cVar;
        this.U = runnable;
        this.W = i;
        this.T = i2;
        this.S = z5;
        m44 m44Var = new m44(this, context, z4, z5);
        this.b = m44Var;
        m44Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            q44 q44Var = new q44(this, context, 2131232141, false);
            this.x = q44Var;
            linearLayout.addView(q44Var);
            q44Var.setContentDescription(on6.M0(2131754751, null));
        }
        if (i == 3) {
            i3 = 2131232140;
        } else {
            i3 = 2131232139;
        }
        i3 = i == 6 ? 2131231068 : i3;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            q44 q44Var2 = new q44(this, context, i3, false);
            this.y = q44Var2;
            linearLayout2.addView(q44Var2);
            q44Var2.setContentDescription(on6.M0(2131745967, null));
            q44Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            q44 q44Var3 = new q44(this, context, 2131232135, false);
            this.H = q44Var3;
            linearLayout3.addView(q44Var3);
            q44Var3.setContentDescription(on6.M0(2131751134, null));
            q44Var3.setAlpha(0.0f);
            q44Var3.a = 98352451L;
        }
        if (!z4) {
            for (int i4 = 0; i4 < 8; i4++) {
                int i5 = h0[i4];
                if (i4 == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                q44 q44Var4 = new q44(this, context, i5, z6);
                q44Var4.setContentDescription(f(i4));
                this.b.addView(q44Var4);
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            s44 s44Var = new s44(this, context);
            this.J = s44Var;
            linearLayout4.addView(s44Var);
            s44Var.h = 3552126;
        }
        this.L = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            q44 q44Var5 = new q44(this, context, 2131232773, true);
            this.I = q44Var5;
            linearLayout5.addView(q44Var5);
            q44Var5.setContentDescription(on6.M0(2131745093, null));
            q44Var5.a = 1434631203L;
            q44Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return on6.M0(2131751154, null);
            case 1:
                return on6.M0(2131751153, null);
            case 2:
                return on6.M0(2131751152, null);
            case 3:
                return on6.M0(2131751151, null);
            case 4:
                return on6.M0(2131751150, null);
            case 5:
                return on6.M0(2131751149, null);
            case 6:
                return on6.M0(2131751148, null);
            case 7:
                return on6.M0(2131751147, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(w64 w64Var) {
        return w64Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return j6c.l0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        if (z && !this.f0) {
            z2 = true;
        } else {
            z2 = false;
        }
        q44 q44Var = this.x;
        if (q44Var != null) {
            i++;
        }
        if (!this.c0 || q44Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.P;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof s44) {
                s44 s44Var = (s44) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < s44Var.b.getChildCount()) {
                    View childAt2 = s44Var.b.getChildAt(i6);
                    if (childAt2 instanceof q44) {
                        q44 q44Var2 = (q44) childAt2;
                        if (i == i7) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        q44Var2.g(z5, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof q44) {
                    q44 q44Var3 = (q44) childAt;
                    if (i == i5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    q44Var3.g(z4, z2);
                }
                i2 = i5;
            }
            if (i >= i5 && i <= i2) {
                this.P = i4;
            }
            i4++;
            i5 = i2 + 1;
        }
        int i8 = this.P;
        s44 s44Var2 = this.J;
        if (i3 != i8) {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = this.N;
            float f2 = this.P;
            float f3 = 1.0f;
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new m02(this, f, f2, (byte) 2));
                this.M.setDuration(350L);
                this.M.setInterpolator(i83.h);
                this.M.start();
            } else {
                this.O = 1.0f;
                this.N = cm.U1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (s44Var2 != null) {
                if (this.P != 1 && !this.h) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3 != s44Var2.n) {
                    s44Var2.n = z3;
                    if (!z3) {
                        s44Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = s44Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        float f4 = s44Var2.r;
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
                        s44Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new h12(s44Var2, (byte) 26));
                        s44Var2.c.setDuration(475L);
                        s44Var2.c.setInterpolator(i83.h);
                        s44Var2.c.start();
                    } else {
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        s44Var2.r = f3;
                        s44Var2.invalidate();
                        s44Var2.requestLayout();
                        s44Var2.c();
                        s44Var2.s.b.invalidate();
                    }
                }
            }
            View childAt3 = this.b.getChildAt(this.P);
            if (this.P >= 2) {
                b(childAt3.getLeft(), childAt3.getRight());
            } else {
                a(0);
            }
        }
        if (this.Q != i) {
            if (s44Var2 != null && this.P == 1 && i >= 1 && i <= s44Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                s44Var2.b(cm.M(i9 - 6), cm.M(i9 + 24));
            }
            this.Q = i;
        }
    }

    public final int k() {
        boolean z = this.S;
        f6c f6cVar = this.s;
        if (z) {
            return lq2.o(j6c.u0(j6c.Fl, f6cVar), 12);
        }
        int i = this.W;
        if (i != 5 && i != 7) {
            return j6c.p1(0.18f, j6c.u0(j6c.yf, f6cVar));
        }
        return j6c.p1(0.09f, this.T);
    }

    public final void l(boolean z) {
        int i;
        q44 q44Var = this.H;
        if (q44Var != null) {
            boolean z2 = this.d0;
            if (z2 || this.e0 != z) {
                this.e0 = z;
                float f = 0.0f;
                if (z2) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    q44Var.setVisibility(i);
                    if (z) {
                        f = 1.0f;
                    }
                    q44Var.setAlpha(f);
                } else {
                    q44Var.setVisibility(0);
                    ViewPropertyAnimator animate = q44Var.animate();
                    if (z) {
                        f = 1.0f;
                    }
                    animate.alpha(f).setDuration(200L).setInterpolator(i83.h).withEndAction(new ytc((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.d0 = false;
            }
        }
    }

    public final void m(boolean z) {
        q44 q44Var = this.y;
        if (q44Var == null) {
            return;
        }
        if (z) {
            q44Var.setBackground(new ro3(k()));
        } else {
            q44Var.setBackground(null);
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
            if (childAt instanceof s44) {
                s44 s44Var = (s44) childAt;
                int i3 = 0;
                while (i3 < s44Var.b.getChildCount()) {
                    s44Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) {
                        public final t44 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r3;
                            int i4 = i2;
                            t44 t44Var = this.b;
                            switch (b) {
                                case 0:
                                    t44Var.h(i4);
                                    return;
                                default:
                                    t44Var.h(i4);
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
                    public final t44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r3;
                        int i4 = i2;
                        t44 t44Var = this.b;
                        switch (b) {
                            case 0:
                                t44Var.h(i4);
                                return;
                            default:
                                t44Var.h(i4);
                                return;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        q44 q44Var = this.I;
        if (q44Var != null) {
            q44Var.setOnClickListener(new kk3(this, (byte) 7));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(cm.M(this.g0), 0, cm.M(11.0f), 0);
        super.onMeasure(i, i2);
    }

    public final void p(java.util.ArrayList r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t44.p(java.util.ArrayList):void");
    }

    public void setAnimatedEmojiCacheType(int i) {
        this.V = i;
    }

    public void setPaddingLeft(float f) {
        this.g0 = f;
    }

    public void e() {
    }

    public void i(q44 q44Var) {
    }
}
