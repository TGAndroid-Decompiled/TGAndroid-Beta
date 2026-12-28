package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class n27 {
    public final g27 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final yd3 d;
    public ys4 e;

    public n27(g27 g27Var, boolean z) {
        this.a = g27Var;
        this.d = (yd3) g27Var.d;
        this.c = z;
    }

    public final o27 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o27 o27Var = (o27) obj;
            if (o27Var.b.equals(str)) {
                return o27Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
