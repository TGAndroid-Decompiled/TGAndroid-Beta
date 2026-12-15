package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class i27 {
    public final c27 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final vl4 d;
    public as4 e;

    public i27(c27 c27Var, boolean z) {
        this.a = c27Var;
        this.d = (vl4) c27Var.d;
        this.c = z;
    }

    public final j27 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j27 j27Var = (j27) obj;
            if (j27Var.b.equals(str)) {
                return j27Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
