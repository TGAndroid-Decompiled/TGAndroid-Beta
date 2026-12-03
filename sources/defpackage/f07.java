package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class f07 {
    public final yz6 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final gj4 d;
    public zq4 e;

    public f07(yz6 yz6Var, boolean z) {
        this.a = yz6Var;
        this.d = (gj4) yz6Var.d;
        this.c = z;
    }

    public final g07 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g07 g07Var = (g07) obj;
            if (g07Var.b.equals(str)) {
                return g07Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
