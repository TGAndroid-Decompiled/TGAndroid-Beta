package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class faf extends b43 {
    public final byte b;

    public faf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                o7f o7fVar = (o7f) obj;
                ok7 c = ok7.c();
                return new b9f(c.b(), (zoa) c.a(zoa.class), new g8f(ok7.c().b(), o7fVar), o7fVar.a);
            case 1:
                ok7 c2 = ok7.c();
                return new ncf(c2.b(), (zoa) c2.a(zoa.class), new ecf(ok7.c().b(), (sbf) obj));
            case 2:
                ok7 c3 = ok7.c();
                return new hff(c3.b(), (zoa) c3.a(zoa.class), new wef(ok7.c().b(), (pef) obj));
            case 3:
                ok7 c4 = ok7.c();
                Context b = ok7.c().b();
                ArrayList arrayList = new ArrayList();
                ((rnf) obj).getClass();
                Object obj2 = new Object();
                o61 o61Var = o61.e;
                fbc.b(b);
                fbc.a().c(o61Var);
                o61.d.contains(new q54("json"));
                arrayList.add(obj2);
                return new oof(c4.b(), (zoa) c4.a(zoa.class));
            default:
                ok7 c5 = ok7.c();
                return new zpf(c5.b(), (zoa) c5.a(zoa.class), new upf(ok7.c().b(), (npf) obj));
        }
    }
}
