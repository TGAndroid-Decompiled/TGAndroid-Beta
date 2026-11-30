package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class l6f extends n23 {
    public final byte b;

    public l6f(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                v3f v3fVar = (v3f) obj;
                rh7 c = rh7.c();
                return new g5f(c.b(), (xla) c.a(xla.class), new n4f(rh7.c().b(), v3fVar), v3fVar.a);
            case 1:
                rh7 c2 = rh7.c();
                return new t8f(c2.b(), (xla) c2.a(xla.class), new k8f(rh7.c().b(), (y7f) obj));
            case 2:
                rh7 c3 = rh7.c();
                return new nbf(c3.b(), (xla) c3.a(xla.class), new bbf(rh7.c().b(), (vaf) obj));
            case 3:
                rh7 c4 = rh7.c();
                Context b = rh7.c().b();
                ArrayList arrayList = new ArrayList();
                ((xjf) obj).getClass();
                Object obj2 = new Object();
                r51 r51Var = r51.e;
                y7c.b(b);
                y7c.a().c(r51Var);
                r51.d.contains(new w34("json"));
                arrayList.add(obj2);
                return new ukf(c4.b(), (xla) c4.a(xla.class));
            default:
                rh7 c5 = rh7.c();
                return new fmf(c5.b(), (xla) c5.a(xla.class), new amf(rh7.c().b(), (tlf) obj));
        }
    }
}
