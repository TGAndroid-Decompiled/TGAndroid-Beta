package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class s97 {
    public final l97 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final lo4 d;
    public dx4 e;

    public s97(l97 l97Var, boolean z) {
        this.a = l97Var;
        this.d = (lo4) l97Var.d;
        this.c = z;
    }

    public final t97 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t97 t97Var = (t97) obj;
            if (t97Var.b.equals(str)) {
                return t97Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
