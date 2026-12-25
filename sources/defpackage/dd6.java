package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dd6 implements Runnable {
    public final byte a = 1;
    public final LaunchActivity b;
    public final TLObject c;
    public final int d;
    public final String e;
    public final TLRPC.TL_error f;
    public final mc6 h;

    public dd6(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, mc6 mc6Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = mc6Var;
    }

    @Override
    public final void run() {
        b61 b0;
        int i;
        int i2;
        String str;
        byte b = this.a;
        mc6 mc6Var = this.h;
        TLRPC.TL_error tL_error = this.f;
        String str2 = this.e;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                String str3 = LaunchActivity.I1;
                if (tL_error != null) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                            b0 = b61.b0(T);
                            i = 2131624021;
                            i2 = 2131743329;
                        } else {
                            b0 = b61.b0(T);
                            i = 2131624012;
                            i2 = 2131743330;
                        }
                        yw2.v(null, i2, b0, i, 36);
                    } else {
                        return;
                    }
                } else if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    LaunchActivity launchActivity = this.b;
                    cq7.w1(launchActivity.S).p4(tL_payments_uniqueStarGift.users, false);
                    cq7.w1(launchActivity.S).i4(tL_payments_uniqueStarGift.chats, false);
                    e T2 = LaunchActivity.T();
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        ndb ndbVar = new ndb(launchActivity, this.d, 0L, null, null);
                        ndbVar.m2(str2, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (T2 != null) {
                            if (T2.getLastStoryViewer() != null && T2.getLastStoryViewer().N0) {
                                T2.getLastStoryViewer().t(ndbVar);
                            } else {
                                T2.showDialog(ndbVar);
                            }
                        } else {
                            ndbVar.show();
                        }
                    }
                }
                try {
                    mc6Var.run();
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                String str4 = LaunchActivity.I1;
                boolean z = tLObject instanceof TLRPC.User;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    cq7.w1(this.d).o4(user, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    launchActivity2.u0(new wx1(bundle));
                } else {
                    StringBuilder p = k09.p("cant import contact token. token=", str2, " err=");
                    if (tL_error == null) {
                        str = null;
                    } else {
                        str = tL_error.text;
                    }
                    p.append(str);
                    rk4.d(p.toString());
                    bxb.v(null, 2131747703, b61.b0((e) y50.g(1, launchActivity2.h0)), null);
                }
                try {
                    mc6Var.run();
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }

    public dd6(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, mc6 mc6Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = mc6Var;
    }
}
