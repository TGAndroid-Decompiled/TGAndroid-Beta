package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class q07 {
    public final j07 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final qj4 d;
    public hr4 e;

    public q07(j07 j07Var, boolean z) {
        this.a = j07Var;
        this.d = (qj4) j07Var.d;
        this.c = z;
    }

    public final r07 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r07 r07Var = (r07) obj;
            if (r07Var.b.equals(str)) {
                return r07Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
