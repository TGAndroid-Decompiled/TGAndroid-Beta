package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e44 {
    public final ArrayList a = new ArrayList();
    public final w44 b;

    public e44(w44 w44Var) {
        this.b = w44Var;
    }

    public final void a(String str, boolean z) {
        w44 w44Var = this.b;
        int i = w44Var.d1;
        String y = xg4.y("gif_search_", str, "_");
        if (!z || !w44Var.m0.containsKey(y)) {
            String str2 = str;
            zj1 zj1Var = new zj1(this, str2, z, y, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(y);
                gk7.a0(i).N(y, zj1Var);
                return;
            }
            qh7 s1 = qh7.s1(i);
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
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, zj1Var, 2);
        }
    }
}
