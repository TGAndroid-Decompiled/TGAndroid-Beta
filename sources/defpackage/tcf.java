package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class tcf extends m43 {
    public final byte b;

    public tcf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                daf dafVar = (daf) obj;
                mm7 c = mm7.c();
                return new pbf(c.b(), (qra) c.a(qra.class), new vaf(mm7.c().b(), dafVar), dafVar.a);
            case 1:
                mm7 c2 = mm7.c();
                return new bff(c2.b(), (qra) c2.a(qra.class), new sef(mm7.c().b(), (gef) obj));
            case 2:
                mm7 c3 = mm7.c();
                return new whf(c3.b(), (qra) c3.a(qra.class), new khf(mm7.c().b(), (dhf) obj));
            case 3:
                mm7 c4 = mm7.c();
                Context b = mm7.c().b();
                ArrayList arrayList = new ArrayList();
                ((fqf) obj).getClass();
                Object obj2 = new Object();
                z61 z61Var = z61.e;
                udc.b(b);
                udc.a().c(z61Var);
                z61.d.contains(new z54("json"));
                arrayList.add(obj2);
                return new crf(c4.b(), (qra) c4.a(qra.class));
            default:
                mm7 c5 = mm7.c();
                return new nsf(c5.b(), (qra) c5.a(qra.class), new isf(mm7.c().b(), (bsf) obj));
        }
    }
}
