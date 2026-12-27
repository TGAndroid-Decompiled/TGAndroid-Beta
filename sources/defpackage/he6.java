package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class he6 implements qhe {
    public final byte a;
    public final int b;
    public final String c;
    public final Object d;
    public final Object e;
    public final Object f;

    public he6(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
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
                kq7 kq7Var = (kq7) obj3;
                f31 f31Var = (f31) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    user = kq7Var.b2(l);
                } else {
                    user = null;
                }
                int i = this.b;
                if (user != null && !zfe.D(user)) {
                    launchActivity.Y(i, user, this.c, f31Var);
                    return;
                }
                if (f31Var != null) {
                    f31Var.b();
                }
                if (user != null) {
                    launchActivity.n0(i, user.id, null);
                    return;
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    ayb.v(null, 2131747703, x51.b0(R), null);
                    return;
                }
                return;
            default:
                Context context = (Context) obj3;
                krd krdVar = (krd) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new iab(context, krdVar, this.b, this.c, arrayList, false).show();
                    return;
                }
                return;
        }
    }
}
