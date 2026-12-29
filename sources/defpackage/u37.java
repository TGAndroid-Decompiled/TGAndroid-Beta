package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class u37 {
    public final n37 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final zd3 d;
    public zs4 e;

    public u37(n37 n37Var, boolean z) {
        this.a = n37Var;
        this.d = (zd3) n37Var.d;
        this.c = z;
    }

    public final v37 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v37 v37Var = (v37) obj;
            if (v37Var.b.equals(str)) {
                return v37Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
