package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class e07 {
    public final xz6 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final fj4 d;
    public xq4 e;

    public e07(xz6 xz6Var, boolean z) {
        this.a = xz6Var;
        this.d = (fj4) xz6Var.d;
        this.c = z;
    }

    public final f07 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f07 f07Var = (f07) obj;
            if (f07Var.b.equals(str)) {
                return f07Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
