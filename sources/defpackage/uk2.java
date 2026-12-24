package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class uk2 extends k11 {
    public static final int e2 = -2;
    public final TL_account.TL_connectedBot R1;
    public final TLRPC.User S1;
    public final u71 T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final f81 W1;
    public final f81 X1;
    public suc Y1;
    public boolean Z1;
    public Boolean a2;
    public int b2;
    public int c2;
    public int d2;

    public uk2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, ds7 ds7Var, h8c h8cVar) {
        super(2, h8cVar, (Context) activity, false);
        this.R1 = tL_connectedBot;
        TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(tL_connectedBot.bot_id));
        this.S1 = a2;
        this.D1 = cn.M(36.0f);
        this.t1 = 0.15f;
        u71 u71Var = new u71(activity, this.a, new mg2(this, (byte) 5), h8cVar);
        this.T1 = u71Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.Z1 = tL_businessBotRecipients.exclude_selected;
        u71Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        le0 le0Var = new le0((h8c) null);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(40.0f));
        le0Var.q(a2);
        yg0Var.g(a2, le0Var);
        linearLayout.addView(yg0Var, mgf.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        n9c.X(textView, l8c.A6, h8cVar);
        textView.setGravity(17);
        textView.setTypeface(cn.o());
        textView.setText(uwc.r(a2));
        linearLayout.addView(textView, mgf.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.n1.setTitle(uwc.r(a2));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        n9c.X(textView2, l8c.s6, h8cVar);
        dg9.q(textView2, 17, null, 2131745113);
        linearLayout.addView(textView2, mgf.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = uwc.p(a2);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            n9c.X(textView3, l8c.Rc, h8cVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, mgf.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = l8c.U6;
        o0(l8c.u0(i, this.K0));
        H(i);
        this.b2 = this.I0;
        uo9 uo9Var = this.m1;
        int i2 = this.v0;
        uo9Var.setPadding(i2, 0, i2, cn.M(72.0f));
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 14));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        frameLayout.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.q1(0.0f, l8c.u0(i, this.K0)), l8c.u0(i, this.K0), l8c.u0(i, this.K0)}));
        f81 f81Var = new f81(h8cVar, activity, true);
        f81Var.setRoundRadius(24);
        this.W1 = f81Var;
        int u0 = l8c.u0(l8c.fk, this.K0);
        this.d2 = u0;
        f81Var.setColor(u0);
        f81Var.setText(xo6.M0(2131743651, null));
        f81Var.setOnClickListener(new b0(this, tL_connectedBot, ds7Var, (byte) 23));
        frameLayout.addView(f81Var, mgf.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        f81 f81Var2 = new f81(h8cVar, activity, true);
        f81Var2.setRoundRadius(24);
        this.X1 = f81Var2;
        f81Var2.setText(xo6.M0(2131752728, null));
        f81Var2.setOnClickListener(new ve1(this, tL_connectedBot, (byte) 21));
        frameLayout.addView(f81Var2, mgf.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        U0(false);
        FrameLayout.LayoutParams e = mgf.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.v0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        suc sucVar = this.Y1;
        if (sucVar != null) {
            sucVar.O(false);
        }
    }

    @Override
    public final boolean A() {
        u71 u71Var = this.T1;
        if (u71Var != null) {
            u71Var.g();
        }
        return false;
    }

    @Override
    public final boolean B() {
        u71 u71Var = this.T1;
        if (u71Var != null && u71Var.g()) {
            return false;
        }
        return this.f0;
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, true, new pc2(this, (byte) 4), this.K0);
        this.Y1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return null;
    }

    @Override
    public final void H0(float f) {
        p5b titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void U0(boolean z) {
        final boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        int i2 = 0;
        u71 u71Var = this.T1;
        if (u71Var != null && u71Var.g()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = this.a2;
        if (bool != null && bool.booleanValue() == z2) {
            return;
        }
        this.a2 = Boolean.valueOf(z2);
        float f9 = 0.0f;
        f81 f81Var = this.X1;
        f81 f81Var2 = this.W1;
        float f10 = 0.8f;
        if (!z) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            f81Var.setVisibility(i);
            f81Var.animate().cancel();
            if (z2) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            f81Var.setAlpha(f5);
            if (z2) {
                f6 = 1.0f;
            } else {
                f6 = 0.8f;
            }
            f81Var.setScaleX(f6);
            if (z2) {
                f7 = 1.0f;
            } else {
                f7 = 0.8f;
            }
            f81Var.setScaleY(f7);
            if (z2) {
                i2 = 8;
            }
            f81Var2.setVisibility(i2);
            f81Var2.animate().cancel();
            if (!z2) {
                f9 = 1.0f;
            }
            f81Var2.setAlpha(f9);
            if (!z2) {
                f8 = 1.0f;
            } else {
                f8 = 0.8f;
            }
            f81Var2.setScaleX(f8);
            if (!z2) {
                f10 = 1.0f;
            }
            f81Var2.setScaleY(f10);
            return;
        }
        f81Var.setVisibility(0);
        ViewPropertyAnimator animate = f81Var.animate();
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.8f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (z2) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        ViewPropertyAnimator duration = scaleX.scaleY(f3).setDuration(320L);
        m93 m93Var = m93.h;
        duration.setInterpolator(m93Var).withEndAction(new Runnable(this) {
            public final uk2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                uk2 uk2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            uk2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            uk2Var.W1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
        f81Var2.setVisibility(0);
        ViewPropertyAnimator animate2 = f81Var2.animate();
        if (!z2) {
            f9 = 1.0f;
        }
        ViewPropertyAnimator alpha2 = animate2.alpha(f9);
        if (!z2) {
            f4 = 1.0f;
        } else {
            f4 = 0.8f;
        }
        ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
        if (!z2) {
            f10 = 1.0f;
        }
        scaleX2.scaleY(f10).setDuration(320L).setInterpolator(m93Var).withEndAction(new Runnable(this) {
            public final uk2 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                boolean z3 = z2;
                uk2 uk2Var = this.b;
                switch (b) {
                    case 0:
                        if (!z3) {
                            uk2Var.X1.setVisibility(8);
                            return;
                        }
                        return;
                    default:
                        if (z3) {
                            uk2Var.W1.setVisibility(8);
                            return;
                        }
                        return;
                }
            }
        }).start();
    }

    @Override
    public final void l0() {
        int i;
        try {
            super.l0();
            int i2 = l8c.U6;
            int u0 = l8c.u0(i2, this.K0);
            if (u0 != this.c2) {
                this.c2 = u0;
                o0(u0);
                FrameLayout frameLayout = this.V1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.q1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = l8c.u0(l8c.fk, this.K0);
            f81 f81Var = this.W1;
            if (f81Var != null && u02 != this.d2) {
                this.d2 = u02;
                f81Var.setColor(u02);
            }
            int u03 = l8c.u0(i2, this.K0);
            if (this.H0 < 0 && (i = this.I0) == this.b2 && u03 != i) {
                this.I0 = u03;
                this.b2 = u03;
                t0(u03);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
