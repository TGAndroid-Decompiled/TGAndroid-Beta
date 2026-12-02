package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class gaf extends b43 {
    public final byte b;

    public gaf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                p7f p7fVar = (p7f) obj;
                pk7 c = pk7.c();
                return new c9f(c.b(), (apa) c.a(apa.class), new h8f(pk7.c().b(), p7fVar), p7fVar.a);
            case 1:
                pk7 c2 = pk7.c();
                return new ocf(c2.b(), (apa) c2.a(apa.class), new fcf(pk7.c().b(), (tbf) obj));
            case 2:
                pk7 c3 = pk7.c();
                return new iff(c3.b(), (apa) c3.a(apa.class), new xef(pk7.c().b(), (qef) obj));
            case 3:
                pk7 c4 = pk7.c();
                Context b = pk7.c().b();
                ArrayList arrayList = new ArrayList();
                ((snf) obj).getClass();
                Object obj2 = new Object();
                o61 o61Var = o61.e;
                gbc.b(b);
                gbc.a().c(o61Var);
                o61.d.contains(new q54("json"));
                arrayList.add(obj2);
                return new pof(c4.b(), (apa) c4.a(apa.class));
            default:
                pk7 c5 = pk7.c();
                return new aqf(c5.b(), (apa) c5.a(apa.class), new vpf(pk7.c().b(), (opf) obj));
        }
    }
}
