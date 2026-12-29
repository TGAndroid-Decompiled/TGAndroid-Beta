package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class d54 {
    public final ArrayList a = new ArrayList();
    public final u54 b;

    public d54(u54 u54Var) {
        this.b = u54Var;
    }

    public final void a(String str, boolean z) {
        u54 u54Var = this.b;
        int i = u54Var.g1;
        String o = zt6.o("gif_search_", str, "_");
        if (!z || !u54Var.p0.containsKey(o)) {
            String str2 = str;
            jk1 jk1Var = new jk1(this, str2, z, o, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(o);
                cn7.c0(i).P(o, jk1Var);
                return;
            }
            mk7 w1 = mk7.w1(i);
            TLObject g2 = w1.g2(w1.u3);
            if (!(g2 instanceof k2d)) {
                return;
            }
            arrayList.add(o);
            ?? tLMethod = new TLMethod();
            if (str2 == null) {
                str2 = "";
            }
            tLMethod.query = str2;
            tLMethod.bot = w1.u1((k2d) g2);
            tLMethod.offset = "";
            tLMethod.peer = new TLObject();
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, jk1Var, 2);
        }
    }
}
