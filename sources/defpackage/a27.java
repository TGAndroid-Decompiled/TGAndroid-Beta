package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class a27 {
    public final u17 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final so4 d;
    public pr4 e;

    public a27(u17 u17Var, boolean z) {
        this.a = u17Var;
        this.d = (so4) u17Var.d;
        this.c = z;
    }

    public final b27 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b27 b27Var = (b27) obj;
            if (b27Var.b.equals(str)) {
                return b27Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
