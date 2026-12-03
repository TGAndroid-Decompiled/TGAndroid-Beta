package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a44 {
    public final ArrayList a = new ArrayList();
    public final s44 b;

    public a44(s44 s44Var) {
        this.b = s44Var;
    }

    public final void a(String str, boolean z) {
        s44 s44Var = this.b;
        int i = s44Var.d1;
        String x = en4.x("gif_search_", str, "_");
        if (!z || !s44Var.m0.containsKey(x)) {
            String str2 = str;
            uj1 uj1Var = new uj1(this, str2, z, x, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(x);
                pj7.a0(i).N(x, uj1Var);
                return;
            }
            ah7 s1 = ah7.s1(i);
            TLObject c2 = s1.c2(s1.r3);
            if (!(c2 instanceof TLRPC.User)) {
                return;
            }
            arrayList.add(x);
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tL_messages_getInlineBotResults.query = str2;
            tL_messages_getInlineBotResults.bot = s1.q1((TLRPC.User) c2);
            tL_messages_getInlineBotResults.offset = "";
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, uj1Var, 2);
        }
    }
}
