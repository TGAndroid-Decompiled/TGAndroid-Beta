package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class me6 implements kyc {
    public final byte a;
    public final int b;
    public final String c;
    public final Object d;
    public final Object e;
    public final Object f;

    public me6(int i, String str, TLRPC.User user, hxc hxcVar, x88 x88Var) {
        this.a = (byte) 2;
        this.b = i;
        this.c = str;
        this.d = user;
        this.e = hxcVar;
        this.f = x88Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        byte b = this.a;
        String str = this.c;
        int i = this.b;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                pq7 pq7Var = (pq7) obj3;
                l31 l31Var = (l31) obj2;
                Long l = (Long) obj;
                String str2 = LaunchActivity.J1;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    user = pq7Var.a2(l);
                } else {
                    user = null;
                }
                if (user != null && !uwc.D(user)) {
                    launchActivity.Y(i, user, str, l31Var);
                    return;
                }
                if (l31Var != null) {
                    l31Var.b();
                }
                if (user != null) {
                    launchActivity.n0(i, user.id, null);
                    return;
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    xyb.v(null, 2131747700, d61.b0(R), null);
                    return;
                }
                return;
            case 1:
                Context context = (Context) obj3;
                h8c h8cVar = (h8c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new pab(context, h8cVar, this.b, this.c, arrayList, false).show();
                    return;
                }
                return;
            default:
                TLRPC.User user2 = (TLRPC.User) obj4;
                hxc hxcVar = (hxc) obj3;
                x88 x88Var = (x88) obj2;
                String str3 = (String) obj;
                if ("WALLET_SEND_UNCERTAIN".equals(str3)) {
                    oxc.h(i, str, user2.id);
                    if (hxcVar != null) {
                        hxcVar.run();
                    }
                    nxc.j(nxc.k(), str3);
                    return;
                }
                oxc.a(i, str);
                nxc.j(x88Var.j(), str3);
                return;
        }
    }

    public me6(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }
}
