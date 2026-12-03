package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q36 implements Runnable {
    public final byte a = 1;
    public final LaunchActivity b;
    public final TLObject c;
    public final int d;
    public final String e;
    public final TLRPC.TL_error f;
    public final nk5 h;

    public q36(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, nk5 nk5Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = nk5Var;
    }

    @Override
    public final void run() {
        b41 b0;
        int i;
        int i2;
        String str;
        byte b = this.a;
        nk5 nk5Var = this.h;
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
                            b0 = b41.b0(S);
                            i = 2131624021;
                            i2 = 2131743521;
                        } else {
                            b0 = b41.b0(S);
                            i = 2131624012;
                            i2 = 2131743522;
                        }
                        wt2.v(null, i2, b0, i, 36);
                    } else {
                        return;
                    }
                } else if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    LaunchActivity launchActivity = this.b;
                    yg7.s1(launchActivity.P).i4(tL_payments_uniqueStarGift.users, false);
                    yg7.s1(launchActivity.P).b4(tL_payments_uniqueStarGift.chats, false);
                    e S2 = LaunchActivity.S();
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        p0b p0bVar = new p0b(launchActivity, this.d, 0L, null, null);
                        p0bVar.h2(str2, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (S2 != null) {
                            if (S2.getLastStoryViewer() != null && S2.getLastStoryViewer().K0) {
                                S2.getLastStoryViewer().t(p0bVar);
                            } else {
                                S2.showDialog(p0bVar);
                            }
                        } else {
                            p0bVar.show();
                        }
                    }
                }
                try {
                    nk5Var.run();
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            default:
                String str4 = LaunchActivity.C1;
                boolean z = tLObject instanceof TLRPC.User;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    yg7.s1(this.d).h4(user, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    launchActivity2.t0(new bw1(bundle));
                } else {
                    StringBuilder p = np8.p("cant import contact token. token=", str2, " err=");
                    if (tL_error == null) {
                        str = null;
                    } else {
                        str = tL_error.text;
                    }
                    p.append(str);
                    ue4.d(p.toString());
                    ttb.x(null, 2131747852, b41.b0((e) z00.g(1, launchActivity2.e0)), null);
                }
                try {
                    nk5Var.run();
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
        }
    }

    public q36(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, nk5 nk5Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = nk5Var;
    }
}
