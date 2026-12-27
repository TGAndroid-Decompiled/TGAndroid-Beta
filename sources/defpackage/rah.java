package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class rah extends x63 {
    public final byte b;

    public rah(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                b8h b8hVar = (b8h) obj;
                bu7 c = bu7.c();
                return new m9h(c.b(), (x1b) c.a(x1b.class), new s8h(bu7.c().b(), b8hVar), b8hVar.a);
            case 1:
                bu7 c2 = bu7.c();
                return new zch(c2.b(), (x1b) c2.a(x1b.class), new qch(bu7.c().b(), (dch) obj));
            case 2:
                bu7 c3 = bu7.c();
                return new tfh(c3.b(), (x1b) c3.a(x1b.class), new hfh(bu7.c().b(), (afh) obj));
            case 3:
                bu7 c4 = bu7.c();
                Context b = bu7.c().b();
                ArrayList arrayList = new ArrayList();
                ((coh) obj).getClass();
                Object obj2 = new Object();
                n81 n81Var = n81.e;
                s9e.b(b);
                s9e.a().c(n81Var);
                n81.d.contains(new la4("json"));
                arrayList.add(obj2);
                return new zoh(c4.b(), (x1b) c4.a(x1b.class));
            default:
                bu7 c5 = bu7.c();
                return new lqh(c5.b(), (x1b) c5.a(x1b.class), new gqh(bu7.c().b(), (yph) obj));
        }
    }
}
