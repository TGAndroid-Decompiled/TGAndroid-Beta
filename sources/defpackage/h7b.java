package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class h7b extends d01 implements uv7 {
    public final long R1;
    public final ys0 S1;
    public final FrameLayout T1;
    public final lo4 U1;
    public Runnable V1;
    public final p5c W1;
    public final boolean X1;
    public o4f Y1;
    public boolean Z1;

    public h7b(Context context, wie wieVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, (e) null, false, false, wieVar);
        p5c n1;
        boolean z;
        String str2;
        String str3;
        this.t1 = 0.2f;
        this.V1 = runnable;
        if (j2 == 0) {
            n1 = null;
        } else {
            n1 = gj7.w1(this.a).n1(j2);
        }
        this.W1 = n1;
        o5b v = o5b.v(this.a, false);
        if (n1 != null && gj7.w1(v.a).r4.A0.f) {
            z = ck0.h().j();
        } else {
            z = true;
        }
        this.X1 = z;
        D();
        kf9 kf9Var = this.m1;
        int i2 = this.v0;
        kf9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new i79(this, (byte) 15));
        this.m1.z1();
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        q0(aje.c5);
        this.R1 = j;
        ys0 ys0Var = new ys0(this.a, wieVar, context);
        TextView textView = (TextView) ys0Var.e;
        this.S1 = ys0Var;
        ((TextView) ys0Var.b).setText(ki6.G((int) Math.max(0L, j - o5b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
        if (i == 1) {
            str2 = "StarsNeededTextBuySubscription";
        } else {
            if (i != 2) {
                if (i == 7) {
                    str2 = "StarsNeededTextKeepBotSubscription";
                } else if (i == 8) {
                    str2 = "StarsNeededTextKeepBizSubscription";
                } else if (i != 3) {
                    if (i == 4) {
                        str2 = "StarsNeededTextLink";
                        if (str == null) {
                            str3 = "StarsNeededTextLink";
                        } else {
                            str3 = "StarsNeededTextLink_" + str.toLowerCase();
                        }
                        String N0 = ki6.N0(str3);
                        if ((N0.startsWith("LOC_ERR") ? null : N0) != null) {
                            str2 = str3;
                        }
                    } else if (i == 5) {
                        str2 = "StarsNeededTextReactions";
                    } else if (i == 6) {
                        str2 = "StarsNeededTextGift";
                    } else if (i == 12) {
                        str2 = "StarsNeededTextGiftChannel";
                    } else if (i == 13) {
                        str2 = "StarsNeededTextPrivateMessage";
                    } else if (i == 10) {
                        str2 = "StarsNeededTextGiftUpgrade";
                    } else if (i == 11) {
                        str2 = "StarsNeededTextGiftTransfer";
                    } else if (i == 9) {
                        str2 = "StarsNeededBizText";
                    } else if (i == 14) {
                        str2 = "StarsNeededTextGiftBuyResale";
                    } else if (i == 15) {
                        str2 = "StarsNeededTextSearch";
                    } else if (i == 16) {
                        str2 = "StarsNeededRemoveGiftDescription";
                    } else if (i == 17) {
                        str2 = "StarsNeededLiveComments";
                    } else {
                        str2 = "StarsNeededText";
                    }
                }
            }
            str2 = "StarsNeededTextKeepSubscription";
        }
        if (TextUtils.isEmpty(str2)) {
            textView.setText("");
        } else {
            String a0 = ki6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(nm.X2(a0 == null ? ki6.N0(str2) : a0));
            textView.setMaxWidth(ym5.a(textView.getText(), textView.getPaint()));
        }
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        kd6 kd6Var = new kd6(context, wieVar);
        frameLayout.setPadding(0, nm.M(11.0f), 0, nm.M(11.0f));
        kd6Var.setTextSize(1, 12.0f);
        cke.X(kd6Var, aje.v6, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        if (z) {
            kd6Var.setText(nm.S2(ki6.M0(2131744420, null), -1, 0, new zya(this, (byte) 12), null));
        } else {
            kd6Var.setText(nm.X2(ki6.M0(2131744502, null)));
        }
        kd6Var.setGravity(17);
        kd6Var.setMaxWidth(ym5.a(kd6Var.getText(), kd6Var.getPaint()));
        frameLayout.addView(kd6Var, nqh.e(-2, -1, 17));
        cke.h(aje.b5, wieVar, frameLayout);
        lo4 lo4Var = new lo4(getContext());
        this.U1 = lo4Var;
        this.b.addView(lo4Var, nqh.c(-1.0f, -1));
        o4f o4fVar = this.Y1;
        if (o4fVar != null) {
            o4fVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        yv7.f(this.a).n(this, yv7.B3);
        yv7.f(this.a).n(this, yv7.E3);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, true, new xq8(this, (byte) 28), this.K0);
        this.Y1 = o4fVar;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        ys0 ys0Var = this.S1;
        if (ys0Var == null) {
            return null;
        }
        return ((TextView) ys0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == yv7.B3 || i == yv7.E3) {
            o4f o4fVar = this.Y1;
            if (o4fVar != null) {
                o4fVar.O(true);
            }
            long j = o5b.v(this.a, false).m().amount;
            long j2 = this.R1;
            ((TextView) this.S1.b).setText(ki6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            a01 a01Var = this.n1;
            if (a01Var != null) {
                a01Var.setTitle(F0());
            }
            if (j >= j2 && (runnable = this.V1) != null) {
                runnable.run();
                this.V1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ys0 ys0Var = this.S1;
        if (ys0Var != null) {
            ((ky4) ys0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        rs1 rs1Var;
        if (!this.X1) {
            du2.v(null, 2131746962, new u41(h31.a(getContext()), this.K0), 2131624238, 36);
        } else if (o5b.v(this.a, false).m().amount >= this.R1) {
            Runnable runnable = this.V1;
            if (runnable != null) {
                runnable.run();
                this.V1 = null;
            }
        } else {
            e R = LaunchActivity.R();
            if (R instanceof yv1) {
                yv1 yv1Var = (yv1) R;
                if (yv1Var.g8() && (rs1Var = yv1Var.e0) != null) {
                    rs1Var.W();
                }
            }
            super.show();
            yv7.f(this.a).b(this, yv7.B3);
            yv7.f(this.a).b(this, yv7.E3);
        }
    }
}
