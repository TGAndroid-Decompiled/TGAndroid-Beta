package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e34 {
    public final ArrayList a = new ArrayList();
    public final w34 b;

    public e34(w34 w34Var) {
        this.b = w34Var;
    }

    public final void a(String str, boolean z) {
        w34 w34Var = this.b;
        int i = w34Var.d1;
        String o = rw6.o("gif_search_", str, "_");
        if (!z || !w34Var.m0.containsKey(o)) {
            String str2 = str;
            gj1 gj1Var = new gj1(this, str2, z, o, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(o);
                ui7.a0(i).N(o, gj1Var);
                return;
            }
            fg7 s1 = fg7.s1(i);
            TLObject c2 = s1.c2(s1.p3);
            if (!(c2 instanceof TLRPC.User)) {
                return;
            }
            arrayList.add(o);
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tL_messages_getInlineBotResults.query = str2;
            tL_messages_getInlineBotResults.bot = s1.q1((TLRPC.User) c2);
            tL_messages_getInlineBotResults.offset = "";
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, gj1Var, 2);
        }
    }
}
