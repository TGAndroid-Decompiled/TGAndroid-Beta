package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q74 {
    public final ArrayList a = new ArrayList();
    public final i84 b;

    public q74(i84 i84Var) {
        this.b = i84Var;
    }

    public final void a(String str, boolean z) {
        i84 i84Var = this.b;
        int i = i84Var.g1;
        String m = ny6.m("gif_search_", str, "_");
        if (!z || !i84Var.p0.containsKey(m)) {
            String str2 = str;
            al1 al1Var = new al1(this, str2, z, m, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(m);
                sr7.a0(i).N(m, al1Var);
                return;
            }
            ep7 s1 = ep7.s1(i);
            TLObject c2 = s1.c2(s1.u3);
            if (!(c2 instanceof TLRPC.User)) {
                return;
            }
            arrayList.add(m);
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tL_messages_getInlineBotResults.query = str2;
            tL_messages_getInlineBotResults.bot = s1.q1((TLRPC.User) c2);
            tL_messages_getInlineBotResults.offset = "";
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, al1Var, 2);
        }
    }
}
