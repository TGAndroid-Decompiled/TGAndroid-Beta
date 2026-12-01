package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class lz6 {
    public final ez6 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final li4 d;
    public eq4 e;

    public lz6(ez6 ez6Var, boolean z) {
        this.a = ez6Var;
        this.d = (li4) ez6Var.d;
        this.c = z;
    }

    public final mz6 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mz6 mz6Var = (mz6) obj;
            if (mz6Var.b.equals(str)) {
                return mz6Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
