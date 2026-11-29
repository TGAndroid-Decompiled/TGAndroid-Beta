package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class fy6 {
    public final zx6 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final tk3 d;
    public ip4 e;

    public fy6(zx6 zx6Var, boolean z) {
        this.a = zx6Var;
        this.d = (tk3) zx6Var.d;
        this.c = z;
    }

    public final gy6 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gy6 gy6Var = (gy6) obj;
            if (gy6Var.b.equals(str)) {
                return gy6Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
