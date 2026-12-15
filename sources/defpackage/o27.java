package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class o27 {
    public final i27 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final yl4 d;
    public ds4 e;

    public o27(i27 i27Var, boolean z) {
        this.a = i27Var;
        this.d = (yl4) i27Var.d;
        this.c = z;
    }

    public final p27 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p27 p27Var = (p27) obj;
            if (p27Var.b.equals(str)) {
                return p27Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
