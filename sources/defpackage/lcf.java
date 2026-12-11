package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class lcf extends k43 {
    public final byte b;

    public lcf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                u9f u9fVar = (u9f) obj;
                zl7 c = zl7.c();
                return new hbf(c.b(), (jra) c.a(jra.class), new maf(zl7.c().b(), u9fVar), u9fVar.a);
            case 1:
                zl7 c2 = zl7.c();
                return new tef(c2.b(), (jra) c2.a(jra.class), new kef(zl7.c().b(), (ydf) obj));
            case 2:
                zl7 c3 = zl7.c();
                return new ohf(c3.b(), (jra) c3.a(jra.class), new chf(zl7.c().b(), (vgf) obj));
            case 3:
                zl7 c4 = zl7.c();
                Context b = zl7.c().b();
                ArrayList arrayList = new ArrayList();
                ((xpf) obj).getClass();
                Object obj2 = new Object();
                z61 z61Var = z61.e;
                pdc.b(b);
                pdc.a().c(z61Var);
                z61.d.contains(new x54("json"));
                arrayList.add(obj2);
                return new uqf(c4.b(), (jra) c4.a(jra.class));
            default:
                zl7 c5 = zl7.c();
                return new fsf(c5.b(), (jra) c5.a(jra.class), new asf(zl7.c().b(), (trf) obj));
        }
    }
}
