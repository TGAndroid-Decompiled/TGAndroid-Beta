package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class mz6 {
    public final fz6 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final mi4 d;
    public fq4 e;

    public mz6(fz6 fz6Var, boolean z) {
        this.a = fz6Var;
        this.d = (mi4) fz6Var.d;
        this.c = z;
    }

    public final nz6 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nz6 nz6Var = (nz6) obj;
            if (nz6Var.b.equals(str)) {
                return nz6Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
