package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class r37 {
    public final l37 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final gm3 d;
    public ds4 e;

    public r37(l37 l37Var, boolean z) {
        this.a = l37Var;
        this.d = (gm3) l37Var.d;
        this.c = z;
    }

    public final s37 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s37 s37Var = (s37) obj;
            if (s37Var.b.equals(str)) {
                return s37Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
