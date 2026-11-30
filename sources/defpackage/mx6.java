package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class mx6 {
    public final fx6 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final ui4 d;
    public dp4 e;

    public mx6(fx6 fx6Var, boolean z) {
        this.a = fx6Var;
        this.d = (ui4) fx6Var.d;
        this.c = z;
    }

    public final nx6 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nx6 nx6Var = (nx6) obj;
            if (nx6Var.b.equals(str)) {
                return nx6Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
