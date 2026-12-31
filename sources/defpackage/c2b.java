package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class c2b extends sz0 implements ss7 {
    public final long R1;
    public final os0 S1;
    public final FrameLayout T1;
    public final zl4 U1;
    public Runnable V1;
    public final h4c W1;
    public final boolean X1;
    public kgf Y1;
    public boolean Z1;

    public c2b(Context context, wue wueVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, (e) null, false, false, wueVar);
        h4c n1;
        boolean z;
        String str2;
        String str3;
        this.t1 = 0.2f;
        this.V1 = runnable;
        if (j2 == 0) {
            n1 = null;
        } else {
            n1 = gg7.w1(this.a).n1(j2);
        }
        this.W1 = n1;
        l0b v = l0b.v(this.a, false);
        if (n1 != null && gg7.w1(v.a).r4.B0.f) {
            z = wj0.h().j();
        } else {
            z = true;
        }
        this.X1 = z;
        D();
        rb9 rb9Var = this.m1;
        int i2 = this.v0;
        rb9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new t39(this, (byte) 15));
        this.m1.z1();
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        p0(ave.c5);
        this.R1 = j;
        os0 os0Var = new os0(this.a, wueVar, context);
        TextView textView = (TextView) os0Var.e;
        this.S1 = os0Var;
        ((TextView) os0Var.b).setText(rf6.G((int) Math.max(0L, j - l0b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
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
                        String N0 = rf6.N0(str3);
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
            String a0 = rf6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(pm.X2(a0 == null ? rf6.N0(str2) : a0));
            textView.setMaxWidth(wj5.a(textView.getText(), textView.getPaint()));
        }
        this.n1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        aa6 aa6Var = new aa6(context, wueVar);
        frameLayout.setPadding(0, pm.M(11.0f), 0, pm.M(11.0f));
        aa6Var.setTextSize(1, 12.0f);
        bwe.X(aa6Var, ave.v6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        if (z) {
            aa6Var.setText(pm.S2(rf6.M0(2131744385, null), -1, 0, new jva(this, (byte) 11), null));
        } else {
            aa6Var.setText(pm.X2(rf6.M0(2131744467, null)));
        }
        aa6Var.setGravity(17);
        aa6Var.setMaxWidth(wj5.a(aa6Var.getText(), aa6Var.getPaint()));
        frameLayout.addView(aa6Var, g2i.e(-2, -1, 17));
        bwe.h(ave.b5, wueVar, frameLayout);
        zl4 zl4Var = new zl4(getContext());
        this.U1 = zl4Var;
        this.b.addView(zl4Var, g2i.c(-1.0f, -1));
        kgf kgfVar = this.Y1;
        if (kgfVar != null) {
            kgfVar.O(false);
        }
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, true, new un8(this, (byte) 28), this.K0);
        this.Y1 = kgfVar;
        return kgfVar;
    }

    @Override
    public final void C() {
        super.C();
        ws7.f(this.a).n(this, ws7.B3);
        ws7.f(this.a).n(this, ws7.E3);
    }

    @Override
    public final CharSequence E0() {
        os0 os0Var = this.S1;
        if (os0Var == null) {
            return null;
        }
        return ((TextView) os0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == ws7.B3 || i == ws7.E3) {
            kgf kgfVar = this.Y1;
            if (kgfVar != null) {
                kgfVar.O(true);
            }
            long j = l0b.v(this.a, false).m().amount;
            long j2 = this.R1;
            ((TextView) this.S1.b).setText(rf6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            pz0 pz0Var = this.n1;
            if (pz0Var != null) {
                pz0Var.setTitle(E0());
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
        os0 os0Var = this.S1;
        if (os0Var != null) {
            ((vv4) os0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        xr1 xr1Var;
        if (!this.X1) {
            os2.v(null, 2131746929, new j41(w21.a(getContext()), this.K0), 2131624238, 36);
        } else if (l0b.v(this.a, false).m().amount >= this.R1) {
            Runnable runnable = this.V1;
            if (runnable != null) {
                runnable.run();
                this.V1 = null;
            }
        } else {
            e R = LaunchActivity.R();
            if (R instanceof wu1) {
                wu1 wu1Var = (wu1) R;
                if (wu1Var.g8() && (xr1Var = wu1Var.e0) != null) {
                    xr1Var.W();
                }
            }
            super.show();
            ws7.f(this.a).b(this, ws7.B3);
            ws7.f(this.a).b(this, ws7.E3);
        }
    }
}
