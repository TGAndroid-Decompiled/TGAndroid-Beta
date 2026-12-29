package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.Date;
import java.util.HashSet;
public final class bda extends gh0 implements rle {
    public final ImageView H;
    public boolean I;
    public final ImageView J;
    public boolean K;
    public k2d L;
    public bxb M;
    public fjc N;
    public final wbb O;
    public int P;
    public final boolean[] s;
    public final ki2 w;
    public final ImageView x;
    public boolean y;

    public bda(Context context, boolean z, boolean z2, ule uleVar, boolean z3) {
        super(context, uleVar);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        float f3;
        this.s = new boolean[1];
        this.K = true;
        this.O = new wbb(this);
        this.d.setTypeface(nm.o());
        this.f.setVisibility(8);
        if (z2) {
            ki2 ki2Var = new ki2(21, uleVar, context);
            this.w = ki2Var;
            ki2Var.b(yle.v5, yle.b5, yle.e7);
            ki2Var.setDrawUnchecked(false);
            ki2Var.setDrawBackgroundAsArc(3);
            boolean z4 = fj6.a0;
            if (z4) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i5 = i4 | 48;
            if (z4) {
                f3 = 0.0f;
            } else {
                f3 = 40.0f;
            }
            addView(ki2Var, euh.d(24, 24.0f, i5, f3, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            ki2 ki2Var2 = new ki2(21, uleVar, context);
            this.w = ki2Var2;
            if (z3) {
                ki2Var2.b(yle.c7, yle.d7, yle.w5);
            } else {
                ki2Var2.b(yle.v5, yle.d7, yle.w5);
            }
            ki2Var2.setDrawUnchecked(true);
            ki2Var2.setDrawBackgroundAsArc(10);
            addView(ki2Var2);
            ki2Var2.a(false, false);
            if (fj6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            ki2Var2.setLayoutParams(euh.d(24, 24.0f, i | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231253);
        int i6 = yle.ld;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView, i6, uleVar, mode);
        if (fj6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, euh.d(32, 32.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231859);
        int i7 = yle.xi;
        ane.s(imageView2, i7, uleVar, mode);
        boolean z5 = fj6.a0;
        if (z5) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        int i8 = i3 | 16;
        if (z5) {
            f = 52.0f;
        } else {
            f = 12.0f;
        }
        if (z5) {
            f2 = 12.0f;
        } else {
            f2 = 52.0f;
        }
        addView(imageView2, euh.d(32, 32.0f, i8, f, 0.0f, f2, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231928);
        ane.s(imageView3, i7, uleVar, mode);
        addView(imageView3, euh.d(32, 32.0f, (fj6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        imageView3.setVisibility(8);
    }

    public static String f(long j) {
        long j2 = j / 3600000;
        long j3 = j % 3600000;
        long j4 = j3 / 60000;
        long j5 = (j3 % 60000) / 1000;
        StringBuilder sb = new StringBuilder();
        if (j2 > 0) {
            sb.append(String.format("%02d", Long.valueOf(j2)));
            sb.append(":");
        }
        sb.append(String.format("%02d", Long.valueOf(j4)));
        sb.append(":");
        sb.append(String.format("%02d", Long.valueOf(j5)));
        return sb.toString();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.t9));
    }

    @Override
    public final boolean b() {
        ki2 ki2Var = this.w;
        if (ki2Var != null && ki2Var.getDrawUnchecked()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(boolean z, boolean z2) {
        ki2 ki2Var = this.w;
        if (ki2Var != null && ki2Var.getVisibility() == 0) {
            ki2Var.a(z, z2);
        }
    }

    public final void g(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        Runnable runnable;
        if (this.K == z) {
            return;
        }
        this.K = z;
        float f3 = 0.0f;
        int i2 = 0;
        ImageView imageView = this.H;
        ImageView imageView2 = this.J;
        if (z2) {
            imageView.setVisibility(0);
            ViewPropertyAnimator animate = imageView.animate();
            if (z && this.y) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f2);
            Runnable runnable2 = null;
            if (z && this.y) {
                runnable = null;
            } else {
                runnable = new Runnable(this) {
                    public final bda b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        bda bdaVar = this.b;
                        switch (b) {
                            case 0:
                                bdaVar.H.setVisibility(8);
                                return;
                            default:
                                bdaVar.J.setVisibility(8);
                                return;
                        }
                    }
                };
            }
            alpha.withEndAction(runnable).start();
            imageView2.setVisibility(0);
            ViewPropertyAnimator animate2 = imageView2.animate();
            if (z && this.I) {
                f3 = 1.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f3);
            if (!z || !this.I) {
                runnable2 = new Runnable(this) {
                    public final bda b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        bda bdaVar = this.b;
                        switch (b) {
                            case 0:
                                bdaVar.H.setVisibility(8);
                                return;
                            default:
                                bdaVar.J.setVisibility(8);
                                return;
                        }
                    }
                };
            }
            alpha2.withEndAction(runnable2).start();
            return;
        }
        imageView.animate().cancel();
        if (z && this.y) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        imageView.setAlpha(f);
        if (z && this.y) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        imageView2.animate().cancel();
        if (z && this.I) {
            f3 = 1.0f;
        }
        imageView2.setAlpha(f3);
        if (!z || !this.I) {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
    }

    public fjc getBoost() {
        return this.N;
    }

    public bxb getChat() {
        return this.M;
    }

    public k2d getUser() {
        return this.L;
    }

    public final void h(int i, bxb bxbVar) {
        float f;
        int i2;
        String M0;
        float f2;
        String str;
        this.x.setVisibility(8);
        this.M = bxbVar;
        this.L = null;
        sd0 sd0Var = this.b;
        sd0Var.o(bxbVar);
        if (qe2.c0(bxbVar)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = nm.M(f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(bxbVar, sd0Var);
        String str2 = bxbVar.title;
        eh0 eh0Var = this.d;
        eh0Var.k(str2);
        eh0Var.i(null);
        if (i <= 0) {
            i = bxbVar.participants_count;
        }
        boolean V = qe2.V(bxbVar);
        if (i >= 1) {
            if (V) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            M0 = fj6.G(i, str, new Object[0]);
        } else {
            if (V) {
                i2 = 2131751313;
            } else {
                i2 = 2131754872;
            }
            M0 = fj6.M0(i2, null);
        }
        setSubtitle(M0);
        ane.W(this.e, yle.l5, this.a);
        if (i > 200) {
            f2 = 0.3f;
        } else {
            f2 = 1.0f;
        }
        i(false, f2);
    }

    public final void i(boolean z, float f) {
        ki2 ki2Var = this.w;
        if (ki2Var != null) {
            if (z) {
                if (Math.abs(ki2Var.getAlpha() - f) > 0.1d) {
                    ki2Var.animate().cancel();
                    ki2Var.animate().alpha(f).start();
                    return;
                }
                return;
            }
            ki2Var.animate().cancel();
            ki2Var.setAlpha(f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O.a.b();
    }

    public void setBoost(fjc fjcVar) {
        this.x.setVisibility(8);
        this.N = fjcVar;
        bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(-gj3.n(fjcVar.peer)));
        this.M = O0;
        sd0 sd0Var = this.b;
        sd0Var.o(O0);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(this.M, sd0Var);
        String str = this.M.title;
        eh0 eh0Var = this.d;
        eh0Var.k(str);
        int i = yle.l5;
        ule uleVar = this.a;
        bwa bwaVar = this.e;
        ane.W(bwaVar, i, uleVar);
        setSubtitle(fj6.a0(null, null, 2131753616, fj6.D0().n0().format(new Date(fjcVar.expires * 1000))));
        int i2 = fjcVar.cooldown_until_date;
        if (i2 > 0) {
            setSubtitle(fj6.a0(null, null, 2131753549, f((i2 * 1000) - System.currentTimeMillis())));
            eh0Var.setAlpha(0.65f);
            bwaVar.setAlpha(0.65f);
            i(false, 0.3f);
            return;
        }
        eh0Var.setAlpha(1.0f);
        bwaVar.setAlpha(1.0f);
        i(false, 1.0f);
    }

    public void setOptions(View.OnClickListener onClickListener) {
        ImageView imageView = this.x;
        if (onClickListener != null) {
            imageView.setVisibility(0);
            imageView.setOnClickListener(onClickListener);
            return;
        }
        imageView.setVisibility(8);
    }

    public void setUser(k2d k2dVar) {
        int i;
        this.x.setVisibility(8);
        this.L = k2dVar;
        this.M = null;
        sd0 sd0Var = this.b;
        sd0Var.p(k2dVar);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(k2dVar, sd0Var);
        String r = faf.r(k2dVar);
        eh0 eh0Var = this.d;
        eh0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (faf.v(k2dVar)) {
            int i2 = k2dVar.bot_active_users;
            if (i2 > 0) {
                setSubtitle(fj6.H(',', "BotUsers", i2));
            } else {
                setSubtitle(fj6.M0(2131753111, null));
            }
        } else {
            setSubtitle(fj6.d0(t9f.w0, k2dVar, zArr, null));
        }
        if (zArr[0]) {
            i = yle.h5;
        } else {
            i = yle.l5;
        }
        ane.W(this.e, i, this.a);
        ki2 ki2Var = this.w;
        if (ki2Var != null) {
            ki2Var.setAlpha(1.0f);
        }
        int v0 = yle.v0(null, yle.t9, false);
        this.P = v0;
        eh0Var.i(this.O.b(k2dVar, v0, false));
    }

    @Override
    public final void updateColors() {
        wbb wbbVar;
        eh0 eh0Var;
        int v0;
        try {
            if (this.L != null && (wbbVar = this.O) != null && (eh0Var = this.d) != null && (v0 = yle.v0(null, yle.t9, false)) != this.P) {
                this.P = v0;
                wbbVar.b(this.L, v0, false);
                eh0Var.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
