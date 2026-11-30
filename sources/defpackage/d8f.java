package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class d8f extends o23 {
    public final byte b;

    public d8f(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                n5f n5fVar = (n5f) obj;
                ui7 c = ui7.c();
                return new z6f(c.b(), (ena) c.a(ena.class), new f6f(ui7.c().b(), n5fVar), n5fVar.a);
            case 1:
                ui7 c2 = ui7.c();
                return new laf(c2.b(), (ena) c2.a(ena.class), new caf(ui7.c().b(), (q9f) obj));
            case 2:
                ui7 c3 = ui7.c();
                return new fdf(c3.b(), (ena) c3.a(ena.class), new ucf(ui7.c().b(), (ncf) obj));
            case 3:
                ui7 c4 = ui7.c();
                Context b = ui7.c().b();
                ArrayList arrayList = new ArrayList();
                ((plf) obj).getClass();
                Object obj2 = new Object();
                r51 r51Var = r51.e;
                f9c.b(b);
                f9c.a().c(r51Var);
                r51.d.contains(new z34("json"));
                arrayList.add(obj2);
                return new mmf(c4.b(), (ena) c4.a(ena.class));
            default:
                ui7 c5 = ui7.c();
                return new xnf(c5.b(), (ena) c5.a(ena.class), new snf(ui7.c().b(), (lnf) obj));
        }
    }
}
