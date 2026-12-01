package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class c9f extends i33 {
    public final byte b;

    public c9f(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                m6f m6fVar = (m6f) obj;
                uj7 c = uj7.c();
                return new y7f(c.b(), (hoa) c.a(hoa.class), new e7f(uj7.c().b(), m6fVar), m6fVar.a);
            case 1:
                uj7 c2 = uj7.c();
                return new kbf(c2.b(), (hoa) c2.a(hoa.class), new bbf(uj7.c().b(), (paf) obj));
            case 2:
                uj7 c3 = uj7.c();
                return new eef(c3.b(), (hoa) c3.a(hoa.class), new tdf(uj7.c().b(), (mdf) obj));
            case 3:
                uj7 c4 = uj7.c();
                Context b = uj7.c().b();
                ArrayList arrayList = new ArrayList();
                ((omf) obj).getClass();
                Object obj2 = new Object();
                c61 c61Var = c61.e;
                hac.b(b);
                hac.a().c(c61Var);
                c61.d.contains(new v44("json"));
                arrayList.add(obj2);
                return new lnf(c4.b(), (hoa) c4.a(hoa.class));
            default:
                uj7 c5 = uj7.c();
                return new wof(c5.b(), (hoa) c5.a(hoa.class), new rof(uj7.c().b(), (kof) obj));
        }
    }
}
