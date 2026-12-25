package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.Date;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class qka extends ci0 implements w6c {
    public final ImageView H;
    public boolean I;
    public final ImageView J;
    public boolean K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public TL_stories.TL_myBoost N;
    public final skb O;
    public int P;
    public final boolean[] s;
    public final dl2 w;
    public final ImageView x;
    public boolean y;

    public qka(Context context, boolean z, boolean z2, z6c z6cVar, boolean z3) {
        super(context, z6cVar);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        float f3;
        this.s = new boolean[1];
        this.K = true;
        this.O = new skb(this);
        this.d.setTypeface(cn.o());
        this.f.setVisibility(8);
        if (z2) {
            dl2 dl2Var = new dl2(21, z6cVar, context);
            this.w = dl2Var;
            dl2Var.b(d7c.v5, d7c.b5, d7c.e7);
            dl2Var.setDrawUnchecked(false);
            dl2Var.setDrawBackgroundAsArc(3);
            boolean z4 = uo6.a0;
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
            addView(dl2Var, eff.d(24, 24.0f, i5, f3, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            dl2 dl2Var2 = new dl2(21, z6cVar, context);
            this.w = dl2Var2;
            if (z3) {
                dl2Var2.b(d7c.c7, d7c.d7, d7c.w5);
            } else {
                dl2Var2.b(d7c.v5, d7c.d7, d7c.w5);
            }
            dl2Var2.setDrawUnchecked(true);
            dl2Var2.setDrawBackgroundAsArc(10);
            addView(dl2Var2);
            dl2Var2.a(false, false);
            if (uo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            dl2Var2.setLayoutParams(eff.d(24, 24.0f, i | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231253);
        int i6 = d7c.ld;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView, i6, z6cVar, mode);
        if (uo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, eff.d(32, 32.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231859);
        int i7 = d7c.xi;
        f8c.s(imageView2, i7, z6cVar, mode);
        boolean z5 = uo6.a0;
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
        addView(imageView2, eff.d(32, 32.0f, i8, f, 0.0f, f2, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231928);
        f8c.s(imageView3, i7, z6cVar, mode);
        addView(imageView3, eff.d(32, 32.0f, (uo6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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
        hashSet.add(Integer.valueOf(d7c.t9));
    }

    @Override
    public final boolean b() {
        dl2 dl2Var = this.w;
        if (dl2Var != null && dl2Var.getDrawUnchecked()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(boolean z, boolean z2) {
        dl2 dl2Var = this.w;
        if (dl2Var != null && dl2Var.getVisibility() == 0) {
            dl2Var.a(z, z2);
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
                    public final qka b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        qka qkaVar = this.b;
                        switch (b) {
                            case 0:
                                qkaVar.H.setVisibility(8);
                                return;
                            default:
                                qkaVar.J.setVisibility(8);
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
                    public final qka b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        qka qkaVar = this.b;
                        switch (b) {
                            case 0:
                                qkaVar.H.setVisibility(8);
                                return;
                            default:
                                qkaVar.J.setVisibility(8);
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

    public TL_stories.TL_myBoost getBoost() {
        return this.N;
    }

    public TLRPC.Chat getChat() {
        return this.M;
    }

    public TLRPC.User getUser() {
        return this.L;
    }

    public final void h(int i, TLRPC.Chat chat) {
        float f;
        int i2;
        String M0;
        float f2;
        String str;
        this.x.setVisibility(8);
        this.M = chat;
        this.L = null;
        le0 le0Var = this.b;
        le0Var.p(chat);
        if (fh2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = cn.M(f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(chat, le0Var);
        String str2 = chat.title;
        ai0 ai0Var = this.d;
        ai0Var.k(str2);
        ai0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = fh2.V(chat);
        if (i >= 1) {
            if (V) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            M0 = uo6.G(i, str, new Object[0]);
        } else {
            if (V) {
                i2 = 2131751313;
            } else {
                i2 = 2131754872;
            }
            M0 = uo6.M0(i2, null);
        }
        setSubtitle(M0);
        f8c.W(this.e, d7c.l5, this.a);
        if (i > 200) {
            f2 = 0.3f;
        } else {
            f2 = 1.0f;
        }
        i(false, f2);
    }

    public final void i(boolean z, float f) {
        dl2 dl2Var = this.w;
        if (dl2Var != null) {
            if (z) {
                if (Math.abs(dl2Var.getAlpha() - f) > 0.1d) {
                    dl2Var.animate().cancel();
                    dl2Var.animate().alpha(f).start();
                    return;
                }
                return;
            }
            dl2Var.animate().cancel();
            dl2Var.setAlpha(f);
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

    public void setBoost(TL_stories.TL_myBoost tL_myBoost) {
        this.x.setVisibility(8);
        this.N = tL_myBoost;
        TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(-im3.n(tL_myBoost.peer)));
        this.M = O0;
        le0 le0Var = this.b;
        le0Var.p(O0);
        int M = cn.M(20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(this.M, le0Var);
        String str = this.M.title;
        ai0 ai0Var = this.d;
        ai0Var.k(str);
        int i = d7c.l5;
        z6c z6cVar = this.a;
        q4b q4bVar = this.e;
        f8c.W(q4bVar, i, z6cVar);
        setSubtitle(uo6.a0(null, null, 2131753616, uo6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 > 0) {
            setSubtitle(uo6.a0(null, null, 2131753549, f((i2 * 1000) - System.currentTimeMillis())));
            ai0Var.setAlpha(0.65f);
            q4bVar.setAlpha(0.65f);
            i(false, 0.3f);
            return;
        }
        ai0Var.setAlpha(1.0f);
        q4bVar.setAlpha(1.0f);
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

    public void setUser(TLRPC.User user) {
        int i;
        this.x.setVisibility(8);
        this.L = user;
        this.M = null;
        le0 le0Var = this.b;
        le0Var.q(user);
        int M = cn.M(20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(user, le0Var);
        String r = lvc.r(user);
        ai0 ai0Var = this.d;
        ai0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (lvc.v(user)) {
            int i2 = user.bot_active_users;
            if (i2 > 0) {
                setSubtitle(uo6.H(',', "BotUsers", i2));
            } else {
                setSubtitle(uo6.M0(2131753111, null));
            }
        } else {
            setSubtitle(uo6.d0(yuc.w0, user, zArr, null));
        }
        if (zArr[0]) {
            i = d7c.h5;
        } else {
            i = d7c.l5;
        }
        f8c.W(this.e, i, this.a);
        dl2 dl2Var = this.w;
        if (dl2Var != null) {
            dl2Var.setAlpha(1.0f);
        }
        int v0 = d7c.v0(null, d7c.t9, false);
        this.P = v0;
        ai0Var.i(this.O.a(user, v0, false));
    }

    @Override
    public final void updateColors() {
        skb skbVar;
        ai0 ai0Var;
        int v0;
        try {
            if (this.L != null && (skbVar = this.O) != null && (ai0Var = this.d) != null && (v0 = d7c.v0(null, d7c.t9, false)) != this.P) {
                this.P = v0;
                skbVar.a(this.L, v0, false);
                ai0Var.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
