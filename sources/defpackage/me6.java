package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class me6 implements cxc {
    public final byte a;
    public final int b;
    public final String c;
    public final Object d;
    public final Object e;
    public final Object f;

    public me6(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                cq7 cq7Var = (cq7) obj3;
                j31 j31Var = (j31) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    user = cq7Var.b2(l);
                } else {
                    user = null;
                }
                int i = this.b;
                if (user != null && !lvc.D(user)) {
                    launchActivity.Y(i, user, this.c, j31Var);
                    return;
                }
                if (j31Var != null) {
                    j31Var.b();
                }
                if (user != null) {
                    launchActivity.n0(i, user.id, null);
                    return;
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    bxb.v(null, 2131747703, b61.b0(R), null);
                    return;
                }
                return;
            default:
                Context context = (Context) obj3;
                z6c z6cVar = (z6c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new q9b(context, z6cVar, this.b, this.c, arrayList, false).show();
                    return;
                }
                return;
        }
    }
}
