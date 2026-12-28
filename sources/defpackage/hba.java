package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.Date;
import java.util.HashSet;
public final class hba extends gh0 implements tie {
    public final ImageView H;
    public boolean I;
    public final ImageView J;
    public boolean K;
    public qzc L;
    public tub M;
    public ngc N;
    public final dab O;
    public int P;
    public final boolean[] s;
    public final ji2 w;
    public final ImageView x;
    public boolean y;

    public hba(Context context, boolean z, boolean z2, wie wieVar, boolean z3) {
        super(context, wieVar);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        float f3;
        this.s = new boolean[1];
        this.K = true;
        this.O = new dab(this);
        this.d.setTypeface(nm.o());
        this.f.setVisibility(8);
        if (z2) {
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.w = ji2Var;
            ji2Var.b(aje.v5, aje.b5, aje.e7);
            ji2Var.setDrawUnchecked(false);
            ji2Var.setDrawBackgroundAsArc(3);
            boolean z4 = ki6.a0;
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
            addView(ji2Var, nqh.d(24, 24.0f, i5, f3, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            ji2 ji2Var2 = new ji2(21, wieVar, context);
            this.w = ji2Var2;
            if (z3) {
                ji2Var2.b(aje.c7, aje.d7, aje.w5);
            } else {
                ji2Var2.b(aje.v5, aje.d7, aje.w5);
            }
            ji2Var2.setDrawUnchecked(true);
            ji2Var2.setDrawBackgroundAsArc(10);
            addView(ji2Var2);
            ji2Var2.a(false, false);
            if (ki6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            ji2Var2.setLayoutParams(nqh.d(24, 24.0f, i | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231253);
        int i6 = aje.ld;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView, i6, wieVar, mode);
        if (ki6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, nqh.d(32, 32.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231859);
        int i7 = aje.xi;
        cke.s(imageView2, i7, wieVar, mode);
        boolean z5 = ki6.a0;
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
        addView(imageView2, nqh.d(32, 32.0f, i8, f, 0.0f, f2, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231928);
        cke.s(imageView3, i7, wieVar, mode);
        addView(imageView3, nqh.d(32, 32.0f, (ki6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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
        hashSet.add(Integer.valueOf(aje.t9));
    }

    @Override
    public final boolean b() {
        ji2 ji2Var = this.w;
        if (ji2Var != null && ji2Var.getDrawUnchecked()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(boolean z, boolean z2) {
        ji2 ji2Var = this.w;
        if (ji2Var != null && ji2Var.getVisibility() == 0) {
            ji2Var.a(z, z2);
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
                    public final hba b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        hba hbaVar = this.b;
                        switch (b) {
                            case 0:
                                hbaVar.H.setVisibility(8);
                                return;
                            default:
                                hbaVar.J.setVisibility(8);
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
                    public final hba b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        hba hbaVar = this.b;
                        switch (b) {
                            case 0:
                                hbaVar.H.setVisibility(8);
                                return;
                            default:
                                hbaVar.J.setVisibility(8);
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

    public ngc getBoost() {
        return this.N;
    }

    public tub getChat() {
        return this.M;
    }

    public qzc getUser() {
        return this.L;
    }

    public final void h(int i, tub tubVar) {
        float f;
        int i2;
        String M0;
        float f2;
        String str;
        this.x.setVisibility(8);
        this.M = tubVar;
        this.L = null;
        sd0 sd0Var = this.b;
        sd0Var.o(tubVar);
        if (pe2.c0(tubVar)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = nm.M(f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(tubVar, sd0Var);
        String str2 = tubVar.title;
        eh0 eh0Var = this.d;
        eh0Var.k(str2);
        eh0Var.i(null);
        if (i <= 0) {
            i = tubVar.participants_count;
        }
        boolean V = pe2.V(tubVar);
        if (i >= 1) {
            if (V) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            M0 = ki6.G(i, str, new Object[0]);
        } else {
            if (V) {
                i2 = 2131751313;
            } else {
                i2 = 2131754872;
            }
            M0 = ki6.M0(i2, null);
        }
        setSubtitle(M0);
        cke.W(this.e, aje.l5, this.a);
        if (i > 200) {
            f2 = 0.3f;
        } else {
            f2 = 1.0f;
        }
        i(false, f2);
    }

    public final void i(boolean z, float f) {
        ji2 ji2Var = this.w;
        if (ji2Var != null) {
            if (z) {
                if (Math.abs(ji2Var.getAlpha() - f) > 0.1d) {
                    ji2Var.animate().cancel();
                    ji2Var.animate().alpha(f).start();
                    return;
                }
                return;
            }
            ji2Var.animate().cancel();
            ji2Var.setAlpha(f);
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

    public void setBoost(ngc ngcVar) {
        this.x.setVisibility(8);
        this.N = ngcVar;
        tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(-fj3.n(ngcVar.peer)));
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
        int i = aje.l5;
        wie wieVar = this.a;
        hua huaVar = this.e;
        cke.W(huaVar, i, wieVar);
        setSubtitle(ki6.a0(null, null, 2131753616, ki6.D0().n0().format(new Date(ngcVar.expires * 1000))));
        int i2 = ngcVar.cooldown_until_date;
        if (i2 > 0) {
            setSubtitle(ki6.a0(null, null, 2131753549, f((i2 * 1000) - System.currentTimeMillis())));
            eh0Var.setAlpha(0.65f);
            huaVar.setAlpha(0.65f);
            i(false, 0.3f);
            return;
        }
        eh0Var.setAlpha(1.0f);
        huaVar.setAlpha(1.0f);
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

    public void setUser(qzc qzcVar) {
        int i;
        this.x.setVisibility(8);
        this.L = qzcVar;
        this.M = null;
        sd0 sd0Var = this.b;
        sd0Var.p(qzcVar);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(qzcVar, sd0Var);
        String r = n6f.r(qzcVar);
        eh0 eh0Var = this.d;
        eh0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (n6f.v(qzcVar)) {
            int i2 = qzcVar.bot_active_users;
            if (i2 > 0) {
                setSubtitle(ki6.H(',', "BotUsers", i2));
            } else {
                setSubtitle(ki6.M0(2131753111, null));
            }
        } else {
            setSubtitle(ki6.d0(b6f.w0, qzcVar, zArr, null));
        }
        if (zArr[0]) {
            i = aje.h5;
        } else {
            i = aje.l5;
        }
        cke.W(this.e, i, this.a);
        ji2 ji2Var = this.w;
        if (ji2Var != null) {
            ji2Var.setAlpha(1.0f);
        }
        int v0 = aje.v0(null, aje.t9, false);
        this.P = v0;
        eh0Var.i(this.O.b(qzcVar, v0, false));
    }

    @Override
    public final void updateColors() {
        dab dabVar;
        eh0 eh0Var;
        int v0;
        try {
            if (this.L != null && (dabVar = this.O) != null && (eh0Var = this.d) != null && (v0 = aje.v0(null, aje.t9, false)) != this.P) {
                this.P = v0;
                dabVar.b(this.L, v0, false);
                eh0Var.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
