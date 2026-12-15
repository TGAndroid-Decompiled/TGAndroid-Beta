package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class l27 {
    public final f27 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final xl4 d;
    public cs4 e;

    public l27(f27 f27Var, boolean z) {
        this.a = f27Var;
        this.d = (xl4) f27Var.d;
        this.c = z;
    }

    public final m27 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m27 m27Var = (m27) obj;
            if (m27Var.b.equals(str)) {
                return m27Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
