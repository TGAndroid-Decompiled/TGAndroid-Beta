package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class g87 {
    public final a87 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final hn4 d;
    public zv4 e;

    public g87(a87 a87Var, boolean z) {
        this.a = a87Var;
        this.d = (hn4) a87Var.d;
        this.c = z;
    }

    public final h87 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h87 h87Var = (h87) obj;
            if (h87Var.b.equals(str)) {
                return h87Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
