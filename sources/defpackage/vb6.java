package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vb6 implements Runnable {
    public final byte a = 1;
    public final LaunchActivity b;
    public final TLObject c;
    public final int d;
    public final String e;
    public final TLRPC.TL_error f;
    public final xb6 h;

    public vb6(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, xb6 xb6Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = xb6Var;
    }

    @Override
    public final void run() {
        d51 b0;
        int i;
        int i2;
        String str;
        byte b = this.a;
        xb6 xb6Var = this.h;
        TLRPC.TL_error tL_error = this.f;
        String str2 = this.e;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                String str3 = LaunchActivity.G1;
                if (tL_error != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                            b0 = d51.b0(S);
                            i = 2131624021;
                            i2 = 2131743402;
                        } else {
                            b0 = d51.b0(S);
                            i = 2131624012;
                            i2 = 2131743403;
                        }
                        xv2.v(null, i2, b0, i, 36);
                    } else {
                        return;
                    }
                } else if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    LaunchActivity launchActivity = this.b;
                    ep7.s1(launchActivity.S).k4(tL_payments_uniqueStarGift.users, false);
                    ep7.s1(launchActivity.S).d4(tL_payments_uniqueStarGift.chats, false);
                    e S2 = LaunchActivity.S();
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        pcb pcbVar = new pcb(launchActivity, this.d, 0L, null, null);
                        pcbVar.j2(str2, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (S2 != null) {
                            if (S2.getLastStoryViewer() != null && S2.getLastStoryViewer().N0) {
                                S2.getLastStoryViewer().t(pcbVar);
                            } else {
                                S2.showDialog(pcbVar);
                            }
                        } else {
                            pcbVar.show();
                        }
                    }
                }
                try {
                    xb6Var.run();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                String str4 = LaunchActivity.G1;
                boolean z = tLObject instanceof TLRPC.User;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    ep7.s1(this.d).j4(user, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    launchActivity2.t0(new zw1(bundle));
                } else {
                    StringBuilder p = wz8.p("cant import contact token. token=", str2, " err=");
                    if (tL_error == null) {
                        str = null;
                    } else {
                        str = tL_error.text;
                    }
                    p.append(str);
                    pj4.d(p.toString());
                    cyb.v(null, 2131747744, d51.b0((e) y40.g(1, launchActivity2.h0)), null);
                }
                try {
                    xb6Var.run();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }

    public vb6(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, xb6 xb6Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = xb6Var;
    }
}
