package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
public final class v84 {
    public final ArrayList a = new ArrayList();
    public final n94 b;

    public v84(n94 n94Var) {
        this.b = n94Var;
    }

    public final void a(String str, boolean z) {
        n94 n94Var = this.b;
        int i = n94Var.g1;
        String n = jz6.n("gif_search_", str, "_");
        if (!z || !n94Var.p0.containsKey(n)) {
            String str2 = str;
            xl1 xl1Var = new xl1(this, str2, z, n, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(n);
                qs7.a0(i).N(n, xl1Var);
                return;
            }
            cq7 w1 = cq7.w1(i);
            TLObject g2 = w1.g2(w1.u3);
            if (!(g2 instanceof TLRPC.User)) {
                return;
            }
            arrayList.add(n);
            TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tLMethod_messages_getInlineBotResults.query = str2;
            tLMethod_messages_getInlineBotResults.bot = w1.u1((TLRPC.User) g2);
            tLMethod_messages_getInlineBotResults.offset = "";
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getInlineBotResults, xl1Var, 2);
        }
    }
}
