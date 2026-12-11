package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class o17 {
    public final i17 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final fj4 d;
    public nr4 e;

    public o17(i17 i17Var, boolean z) {
        this.a = i17Var;
        this.d = (fj4) i17Var.d;
        this.c = z;
    }

    public final p17 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p17 p17Var = (p17) obj;
            if (p17Var.b.equals(str)) {
                return p17Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
