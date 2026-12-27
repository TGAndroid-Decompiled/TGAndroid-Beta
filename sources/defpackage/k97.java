package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class k97 {
    public final e97 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final kc5 d;
    public xw4 e;

    public k97(e97 e97Var, boolean z) {
        this.a = e97Var;
        this.d = (kc5) e97Var.d;
        this.c = z;
    }

    public final l97 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l97 l97Var = (l97) obj;
            if (l97Var.b.equals(str)) {
                return l97Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
