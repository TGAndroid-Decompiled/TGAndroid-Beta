package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l86 implements ubf {
    public final byte a;
    public final int b;
    public final String c;
    public final Object d;
    public final Object e;
    public final Object f;

    public l86(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        k2d k2dVar;
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                mk7 mk7Var = (mk7) obj3;
                e21 e21Var = (e21) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    k2dVar = mk7Var.b2(l);
                } else {
                    k2dVar = null;
                }
                int i = this.b;
                if (k2dVar != null && !faf.D(k2dVar)) {
                    launchActivity.Y(i, k2dVar, this.c, e21Var);
                    return;
                }
                if (e21Var != null) {
                    e21Var.b();
                }
                if (k2dVar != null) {
                    launchActivity.n0(i, k2dVar.id, null);
                    return;
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    mob.w(null, 2131747670, v41.b0(R), null);
                    return;
                }
                return;
            default:
                Context context = (Context) obj3;
                ule uleVar = (ule) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new a1b(context, uleVar, this.b, this.c, arrayList, false).show();
                    return;
                }
                return;
        }
    }
}
