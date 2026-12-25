package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class d97 {
    public final w87 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final jo4 d;
    public bx4 e;

    public d97(w87 w87Var, boolean z) {
        this.a = w87Var;
        this.d = (jo4) w87Var.d;
        this.c = z;
    }

    public final e97 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e97 e97Var = (e97) obj;
            if (e97Var.b.equals(str)) {
                return e97Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
