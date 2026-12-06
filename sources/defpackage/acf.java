package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class acf extends g43 {
    public final byte b;

    public acf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                j9f j9fVar = (j9f) obj;
                gl7 c = gl7.c();
                return new waf(c.b(), (uqa) c.a(uqa.class), new baf(gl7.c().b(), j9fVar), j9fVar.a);
            case 1:
                gl7 c2 = gl7.c();
                return new ief(c2.b(), (uqa) c2.a(uqa.class), new zdf(gl7.c().b(), (ndf) obj));
            case 2:
                gl7 c3 = gl7.c();
                return new dhf(c3.b(), (uqa) c3.a(uqa.class), new rgf(gl7.c().b(), (kgf) obj));
            case 3:
                gl7 c4 = gl7.c();
                Context b = gl7.c().b();
                ArrayList arrayList = new ArrayList();
                ((mpf) obj).getClass();
                Object obj2 = new Object();
                u61 u61Var = u61.e;
                adc.b(b);
                adc.a().c(u61Var);
                u61.d.contains(new v54("json"));
                arrayList.add(obj2);
                return new jqf(c4.b(), (uqa) c4.a(uqa.class));
            default:
                gl7 c5 = gl7.c();
                return new urf(c5.b(), (uqa) c5.a(uqa.class), new prf(gl7.c().b(), (irf) obj));
        }
    }
}
