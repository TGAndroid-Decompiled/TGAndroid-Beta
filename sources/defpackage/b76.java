package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b76 implements Runnable {
    public final byte a = 1;
    public final LaunchActivity b;
    public final TLObject c;
    public final int d;
    public final String e;
    public final TLRPC.TL_error f;
    public final m66 h;

    public b76(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, m66 m66Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = m66Var;
    }

    @Override
    public final void run() {
        v41 b0;
        int i;
        int i2;
        String str;
        byte b = this.a;
        m66 m66Var = this.h;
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
                            b0 = v41.b0(T);
                            i = 2131624021;
                            i2 = 2131743295;
                        } else {
                            b0 = v41.b0(T);
                            i = 2131624012;
                            i2 = 2131743296;
                        }
                        eu2.v(null, i2, b0, i, 36);
                    } else {
                        return;
                    }
                } else if (tLObject instanceof djd) {
                    djd djdVar = (djd) tLObject;
                    LaunchActivity launchActivity = this.b;
                    mk7.w1(launchActivity.S).o4(djdVar.users, false);
                    mk7.w1(launchActivity.S).h4(djdVar.chats, false);
                    e T2 = LaunchActivity.T();
                    TL_stars.StarGift starGift = djdVar.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        v4b v4bVar = new v4b(launchActivity, this.d, 0L, null, null);
                        v4bVar.n2(str2, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (T2 != null) {
                            if (T2.getLastStoryViewer() != null && T2.getLastStoryViewer().N0) {
                                T2.getLastStoryViewer().t(v4bVar);
                            } else {
                                T2.showDialog(v4bVar);
                            }
                        } else {
                            v4bVar.show();
                        }
                    }
                }
                try {
                    m66Var.run();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                String str4 = LaunchActivity.I1;
                boolean z = tLObject instanceof k2d;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    k2d k2dVar = (k2d) tLObject;
                    mk7.w1(this.d).n4(k2dVar, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", k2dVar.id);
                    launchActivity2.u0(new yv1(bundle));
                } else {
                    StringBuilder p = nu8.p("cant import contact token. token=", str2, " err=");
                    if (tL_error == null) {
                        str = null;
                    } else {
                        str = tL_error.text;
                    }
                    p.append(str);
                    ug4.d(p.toString());
                    mob.w(null, 2131747670, v41.b0((e) h50.g(1, launchActivity2.h0)), null);
                }
                try {
                    m66Var.run();
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }

    public b76(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, m66 m66Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = m66Var;
    }
}
