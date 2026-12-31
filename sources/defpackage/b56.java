package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b56 implements yjf {
    public final byte a;
    public final int b;
    public final String c;
    public final Object d;
    public final Object e;
    public final Object f;

    public b56(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        s8d s8dVar;
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                gg7 gg7Var = (gg7) obj3;
                t11 t11Var = (t11) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    s8dVar = gg7Var.b2(l);
                } else {
                    s8dVar = null;
                }
                int i = this.b;
                if (s8dVar != null && !iif.D(s8dVar)) {
                    launchActivity.Y(i, s8dVar, this.c, t11Var);
                    return;
                }
                if (t11Var != null) {
                    t11Var.b();
                }
                if (s8dVar != null) {
                    launchActivity.n0(i, s8dVar.id, null);
                    return;
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    loa.v(null, 2131747670, j41.b0(R), null);
                    return;
                }
                return;
            default:
                Context context = (Context) obj3;
                wue wueVar = (wue) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new iua(context, wueVar, this.b, this.c, arrayList, false).show();
                    return;
                }
                return;
        }
    }
}
