package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class f9f extends i33 {
    public final byte b;

    public f9f(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                p6f p6fVar = (p6f) obj;
                vj7 c = vj7.c();
                return new b8f(c.b(), (koa) c.a(koa.class), new h7f(vj7.c().b(), p6fVar), p6fVar.a);
            case 1:
                vj7 c2 = vj7.c();
                return new nbf(c2.b(), (koa) c2.a(koa.class), new ebf(vj7.c().b(), (saf) obj));
            case 2:
                vj7 c3 = vj7.c();
                return new hef(c3.b(), (koa) c3.a(koa.class), new wdf(vj7.c().b(), (pdf) obj));
            case 3:
                vj7 c4 = vj7.c();
                Context b = vj7.c().b();
                ArrayList arrayList = new ArrayList();
                ((rmf) obj).getClass();
                Object obj2 = new Object();
                c61 c61Var = c61.e;
                kac.b(b);
                kac.a().c(c61Var);
                c61.d.contains(new w44("json"));
                arrayList.add(obj2);
                return new onf(c4.b(), (koa) c4.a(koa.class));
            default:
                vj7 c5 = vj7.c();
                return new zof(c5.b(), (koa) c5.a(koa.class), new uof(vj7.c().b(), (nof) obj));
        }
    }
}
