package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class i86 implements d8f {
    public final byte a;
    public final int b;
    public final String c;
    public final Object d;
    public final Object e;
    public final Object f;

    public i86(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        qzc qzcVar;
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                gj7 gj7Var = (gj7) obj3;
                d21 d21Var = (d21) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    qzcVar = gj7Var.b2(l);
                } else {
                    qzcVar = null;
                }
                int i = this.b;
                if (qzcVar != null && !n6f.D(qzcVar)) {
                    launchActivity.Y(i, qzcVar, this.c, d21Var);
                    return;
                }
                if (d21Var != null) {
                    d21Var.b();
                }
                if (qzcVar != null) {
                    launchActivity.n0(i, qzcVar.id, null);
                    return;
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    emb.w(null, 2131747703, u41.b0(R), null);
                    return;
                }
                return;
            default:
                Context context = (Context) obj3;
                wie wieVar = (wie) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new gza(context, wieVar, this.b, this.c, arrayList, false).show();
                    return;
                }
                return;
        }
    }
}
