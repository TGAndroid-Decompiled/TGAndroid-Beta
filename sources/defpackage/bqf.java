package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bqf extends d73 {
    public final byte b;

    public bqf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                lnf lnfVar = (lnf) obj;
                rt7 c = rt7.c();
                return new xof(c.b(), (f1b) c.a(f1b.class), new dof(rt7.c().b(), lnfVar), lnfVar.a);
            case 1:
                rt7 c2 = rt7.c();
                return new ksf(c2.b(), (f1b) c2.a(f1b.class), new bsf(rt7.c().b(), (orf) obj));
            case 2:
                rt7 c3 = rt7.c();
                return new evf(c3.b(), (f1b) c3.a(f1b.class), new suf(rt7.c().b(), (luf) obj));
            case 3:
                rt7 c4 = rt7.c();
                Context b = rt7.c().b();
                ArrayList arrayList = new ArrayList();
                ((n3g) obj).getClass();
                Object obj2 = new Object();
                r81 r81Var = r81.e;
                fpc.b(b);
                fpc.a().c(r81Var);
                r81.d.contains(new pa4("json"));
                arrayList.add(obj2);
                return new k4g(c4.b(), (f1b) c4.a(f1b.class));
            default:
                rt7 c5 = rt7.c();
                return new v5g(c5.b(), (f1b) c5.a(f1b.class), new q5g(rt7.c().b(), (j5g) obj));
        }
    }
}
