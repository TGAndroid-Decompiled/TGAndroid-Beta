package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class gci extends m23 {
    public final byte b;

    public gci(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                q9i q9iVar = (q9i) obj;
                xj7 c = xj7.c();
                return new bbi(c.b(), (yla) c.a(yla.class), new iai(xj7.c().b(), q9iVar), q9iVar.a);
            case 1:
                xj7 c2 = xj7.c();
                return new nei(c2.b(), (yla) c2.a(yla.class), new fei(xj7.c().b(), (sdi) obj));
            case 2:
                xj7 c3 = xj7.c();
                return new hhi(c3.b(), (yla) c3.a(yla.class), new vgi(xj7.c().b(), (pgi) obj));
            case 3:
                xj7 c4 = xj7.c();
                Context b = xj7.c().b();
                ArrayList arrayList = new ArrayList();
                ((ppi) obj).getClass();
                Object obj2 = new Object();
                y61 y61Var = y61.e;
                ocf.b(b);
                ocf.a().c(y61Var);
                y61.d.contains(new y44("json"));
                arrayList.add(obj2);
                return new mqi(c4.b(), (yla) c4.a(yla.class));
            default:
                xj7 c5 = xj7.c();
                return new xri(c5.b(), (yla) c5.a(yla.class), new sri(xj7.c().b(), (lri) obj));
        }
    }
}
