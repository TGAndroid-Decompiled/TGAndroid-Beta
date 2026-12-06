package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class g46 implements Runnable {
    public final byte a = 1;
    public final LaunchActivity b;
    public final TLObject c;
    public final int d;
    public final String e;
    public final TLRPC.TL_error f;
    public final uh5 h;

    public g46(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, uh5 uh5Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = uh5Var;
    }

    @Override
    public final void run() {
        h41 b0;
        int i;
        int i2;
        String str;
        byte b = this.a;
        uh5 uh5Var = this.h;
        TLRPC.TL_error tL_error = this.f;
        String str2 = this.e;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                String str3 = LaunchActivity.C1;
                if (tL_error != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                            b0 = h41.b0(S);
                            i = 2131624021;
                            i2 = 2131743477;
                        } else {
                            b0 = h41.b0(S);
                            i = 2131624012;
                            i2 = 2131743478;
                        }
                        gu2.u(null, i2, b0, i, 36);
                    } else {
                        return;
                    }
                } else if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    LaunchActivity launchActivity = this.b;
                    qh7.s1(launchActivity.P).k4(tL_payments_uniqueStarGift.users, false);
                    qh7.s1(launchActivity.P).d4(tL_payments_uniqueStarGift.chats, false);
                    e S2 = LaunchActivity.S();
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        m2b m2bVar = new m2b(launchActivity, this.d, 0L, null, null);
                        m2bVar.h2(str2, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (S2 != null) {
                            if (S2.getLastStoryViewer() != null && S2.getLastStoryViewer().K0) {
                                S2.getLastStoryViewer().u(m2bVar);
                            } else {
                                S2.showDialog(m2bVar);
                            }
                        } else {
                            m2bVar.show();
                        }
                    }
                }
                try {
                    uh5Var.run();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                String str4 = LaunchActivity.C1;
                boolean z = tLObject instanceof TLRPC.User;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    qh7.s1(this.d).j4(user, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    launchActivity2.t0(new gw1(bundle));
                } else {
                    StringBuilder p = er8.p("cant import contact token. token=", str2, " err=");
                    if (tL_error == null) {
                        str = null;
                    } else {
                        str = tL_error.text;
                    }
                    p.append(str);
                    if4.d(p.toString());
                    pvb.x(null, 2131747813, h41.b0((e) f10.g(1, launchActivity2.e0)), null);
                }
                try {
                    uh5Var.run();
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }

    public g46(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, uh5 uh5Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = uh5Var;
    }
}
