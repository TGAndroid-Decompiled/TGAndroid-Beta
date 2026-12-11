package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g44 {
    public final ArrayList a = new ArrayList();
    public final y44 b;

    public g44(y44 y44Var) {
        this.b = y44Var;
    }

    public final void a(String str, boolean z) {
        y44 y44Var = this.b;
        int i = y44Var.d1;
        String y = ah4.y("gif_search_", str, "_");
        if (!z || !y44Var.m0.containsKey(y)) {
            String str2 = str;
            bk1 bk1Var = new bk1(this, str2, z, y, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(y);
                zk7.a0(i).N(y, bk1Var);
                return;
            }
            li7 s1 = li7.s1(i);
            TLObject c2 = s1.c2(s1.r3);
            if (!(c2 instanceof TLRPC.User)) {
                return;
            }
            arrayList.add(y);
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tL_messages_getInlineBotResults.query = str2;
            tL_messages_getInlineBotResults.bot = s1.q1((TLRPC.User) c2);
            tL_messages_getInlineBotResults.offset = "";
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, bk1Var, 2);
        }
    }
}
