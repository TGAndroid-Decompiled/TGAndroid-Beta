package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r84 {
    public final ArrayList a = new ArrayList();
    public final j94 b;

    public r84(j94 j94Var) {
        this.b = j94Var;
    }

    public final void a(String str, boolean z) {
        j94 j94Var = this.b;
        int i = j94Var.g1;
        String n = qz6.n("gif_search_", str, "_");
        if (!z || !j94Var.p0.containsKey(n)) {
            String str2 = str;
            tl1 tl1Var = new tl1(this, str2, z, n, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(n);
                at7.b0(i).O(n, tl1Var);
                return;
            }
            kq7 w1 = kq7.w1(i);
            TLObject g2 = w1.g2(w1.u3);
            if (!(g2 instanceof TLRPC.User)) {
                return;
            }
            arrayList.add(n);
            ?? tLMethod = new TLMethod();
            if (str2 == null) {
                str2 = "";
            }
            tLMethod.query = str2;
            tLMethod.bot = w1.u1((TLRPC.User) g2);
            tLMethod.offset = "";
            tLMethod.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, tl1Var, 2);
        }
    }
}
