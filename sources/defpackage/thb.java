package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class thb extends j11 implements r28 {
    public final long R1;
    public final zt0 S1;
    public final FrameLayout T1;
    public final ns4 U1;
    public Runnable V1;
    public final TLRPC.InputPeer W1;
    public final boolean X1;
    public jtc Y1;
    public boolean Z1;

    public thb(Context context, z6c z6cVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, (e) null, false, false, z6cVar);
        TLRPC.InputPeer n1;
        boolean z;
        String str2;
        String str3;
        this.t1 = 0.2f;
        this.V1 = runnable;
        if (j2 == 0) {
            n1 = null;
        } else {
            n1 = cq7.w1(this.a).n1(j2);
        }
        this.W1 = n1;
        zfb v = zfb.v(this.a, false);
        if (n1 != null && cq7.w1(v.a).r4.z0.f) {
            z = yk0.h().j();
        } else {
            z = true;
        }
        this.X1 = z;
        E();
        un9 un9Var = this.m1;
        int i2 = this.v0;
        un9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new nf9(this, (byte) 15));
        this.m1.z1();
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.m1.setItemAnimator(rh3Var);
        p0(d7c.c5);
        this.R1 = j;
        zt0 zt0Var = new zt0(this.a, z6cVar, context);
        TextView textView = (TextView) zt0Var.e;
        this.S1 = zt0Var;
        ((TextView) zt0Var.b).setText(uo6.G((int) Math.max(0L, j - zfb.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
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
                        String N0 = uo6.N0(str3);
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
            String a0 = uo6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(cn.W2(a0 == null ? uo6.N0(str2) : a0));
            textView.setMaxWidth(ss5.a(textView.getText(), textView.getPaint()));
        }
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        tj6 tj6Var = new tj6(context, z6cVar);
        frameLayout.setPadding(0, cn.M(11.0f), 0, cn.M(11.0f));
        tj6Var.setTextSize(1, 12.0f);
        f8c.X(tj6Var, d7c.v6, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        if (z) {
            tj6Var.setText(cn.R2(uo6.M0(2131744420, null), -1, 0, new gab(this, (byte) 11), null));
        } else {
            tj6Var.setText(cn.W2(uo6.M0(2131744502, null)));
        }
        tj6Var.setGravity(17);
        tj6Var.setMaxWidth(ss5.a(tj6Var.getText(), tj6Var.getPaint()));
        frameLayout.addView(tj6Var, eff.e(-2, -1, 17));
        f8c.h(d7c.b5, z6cVar, frameLayout);
        ns4 ns4Var = new ns4(getContext());
        this.U1 = ns4Var;
        this.b.addView(ns4Var, eff.c(-1.0f, -1));
        jtc jtcVar = this.Y1;
        if (jtcVar != null) {
            jtcVar.O(false);
        }
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, true, new my8(this, (byte) 28), this.K0);
        this.Y1 = jtcVar;
        return jtcVar;
    }

    @Override
    public final void D() {
        super.D();
        v28.f(this.a).n(this, v28.B3);
        v28.f(this.a).n(this, v28.E3);
    }

    @Override
    public final CharSequence F0() {
        zt0 zt0Var = this.S1;
        if (zt0Var == null) {
            return null;
        }
        return ((TextView) zt0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == v28.B3 || i == v28.E3) {
            jtc jtcVar = this.Y1;
            if (jtcVar != null) {
                jtcVar.O(true);
            }
            long j = zfb.v(this.a, false).m().amount;
            long j2 = this.R1;
            ((TextView) this.S1.b).setText(uo6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            f11 f11Var = this.n1;
            if (f11Var != null) {
                f11Var.setTitle(F0());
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
        zt0 zt0Var = this.S1;
        if (zt0Var != null) {
            ((o25) zt0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        ju1 ju1Var;
        if (!this.X1) {
            yw2.v(null, 2131746962, new b61(n41.a(getContext()), this.K0), 2131624238, 36);
        } else if (zfb.v(this.a, false).m().amount >= this.R1) {
            Runnable runnable = this.V1;
            if (runnable != null) {
                runnable.run();
                this.V1 = null;
            }
        } else {
            e R = LaunchActivity.R();
            if (R instanceof wx1) {
                wx1 wx1Var = (wx1) R;
                if (wx1Var.d8() && (ju1Var = wx1Var.e0) != null) {
                    ju1Var.W();
                }
            }
            super.show();
            v28.f(this.a).b(this, v28.B3);
            v28.f(this.a).b(this, v28.E3);
        }
    }
}
