package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class c54 {
    public final ArrayList a = new ArrayList();
    public final t54 b;

    public c54(t54 t54Var) {
        this.b = t54Var;
    }

    public final void a(String str, boolean z) {
        t54 t54Var = this.b;
        int i = t54Var.g1;
        String o = ss6.o("gif_search_", str, "_");
        if (!z || !t54Var.p0.containsKey(o)) {
            String str2 = str;
            ik1 ik1Var = new ik1(this, str2, z, o, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(o);
                xl7.b0(i).O(o, ik1Var);
                return;
            }
            gj7 w1 = gj7.w1(i);
            TLObject g2 = w1.g2(w1.u3);
            if (!(g2 instanceof qzc)) {
                return;
            }
            arrayList.add(o);
            ?? tLMethod = new TLMethod();
            if (str2 == null) {
                str2 = "";
            }
            tLMethod.query = str2;
            tLMethod.bot = w1.u1((qzc) g2);
            tLMethod.offset = "";
            tLMethod.peer = new TLObject();
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, ik1Var, 2);
        }
    }
}
