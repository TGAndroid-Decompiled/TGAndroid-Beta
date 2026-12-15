package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class pef extends x43 {
    public final byte b;

    public pef(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                zbf zbfVar = (zbf) obj;
                an7 c = an7.c();
                return new ldf(c.b(), (wsa) c.a(wsa.class), new rcf(an7.c().b(), zbfVar), zbfVar.a);
            case 1:
                an7 c2 = an7.c();
                return new xgf(c2.b(), (wsa) c2.a(wsa.class), new ogf(an7.c().b(), (cgf) obj));
            case 2:
                an7 c3 = an7.c();
                return new sjf(c3.b(), (wsa) c3.a(wsa.class), new gjf(an7.c().b(), (zif) obj));
            case 3:
                an7 c4 = an7.c();
                Context b = an7.c().b();
                ArrayList arrayList = new ArrayList();
                ((csf) obj).getClass();
                Object obj2 = new Object();
                c71 c71Var = c71.e;
                rfc.b(b);
                rfc.a().c(c71Var);
                c71.d.contains(new o64("json"));
                arrayList.add(obj2);
                return new zsf(c4.b(), (wsa) c4.a(wsa.class));
            default:
                an7 c5 = an7.c();
                return new kuf(c5.b(), (wsa) c5.a(wsa.class), new fuf(an7.c().b(), (ytf) obj));
        }
    }
}
