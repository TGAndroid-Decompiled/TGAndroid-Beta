package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class aif extends t43 {
    public final byte b;

    public aif(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                kff kffVar = (kff) obj;
                eo7 c = eo7.c();
                return new wgf(c.b(), (pua) c.a(pua.class), new cgf(eo7.c().b(), kffVar), kffVar.a);
            case 1:
                eo7 c2 = eo7.c();
                return new ikf(c2.b(), (pua) c2.a(pua.class), new zjf(eo7.c().b(), (njf) obj));
            case 2:
                eo7 c3 = eo7.c();
                return new dnf(c3.b(), (pua) c3.a(pua.class), new rmf(eo7.c().b(), (kmf) obj));
            case 3:
                eo7 c4 = eo7.c();
                Context b = eo7.c().b();
                ArrayList arrayList = new ArrayList();
                ((mvf) obj).getClass();
                Object obj2 = new Object();
                z61 z61Var = z61.e;
                iic.b(b);
                iic.a().c(z61Var);
                z61.d.contains(new m64("json"));
                arrayList.add(obj2);
                return new jwf(c4.b(), (pua) c4.a(pua.class));
            default:
                eo7 c5 = eo7.c();
                return new uxf(c5.b(), (pua) c5.a(pua.class), new pxf(eo7.c().b(), (ixf) obj));
        }
    }
}
