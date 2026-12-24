package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
public final class v44 {
    public final ArrayList a = new ArrayList();
    public final n54 b;

    public v44(n54 n54Var) {
        this.b = n54Var;
    }

    public final void a(String str, boolean z) {
        n54 n54Var = this.b;
        int i = n54Var.d1;
        String x = ho4.x("gif_search_", str, "_");
        if (!z || !n54Var.m0.containsKey(x)) {
            String str2 = str;
            bk1 bk1Var = new bk1(this, str2, z, x, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(x);
                en7.a0(i).N(x, bk1Var);
                return;
            }
            pk7 u1 = pk7.u1(i);
            TLObject e2 = u1.e2(u1.r3);
            if (!(e2 instanceof TLRPC.User)) {
                return;
            }
            arrayList.add(x);
            TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tLMethod_messages_getInlineBotResults.query = str2;
            tLMethod_messages_getInlineBotResults.bot = u1.s1((TLRPC.User) e2);
            tLMethod_messages_getInlineBotResults.offset = "";
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getInlineBotResults, bk1Var, 2);
        }
    }
}
