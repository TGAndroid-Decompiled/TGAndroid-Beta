package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f24 {
    public final ArrayList a = new ArrayList();
    public final x24 b;

    public f24(x24 x24Var) {
        this.b = x24Var;
    }

    public final void a(String str, boolean z) {
        x24 x24Var = this.b;
        int i = x24Var.d1;
        String y = me4.y("gif_search_", str, "_");
        if (!z || !x24Var.m0.containsKey(y)) {
            String str2 = str;
            ui1 ui1Var = new ui1(this, str2, z, y, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(y);
                rg7.a0(i).N(y, ui1Var);
                return;
            }
            ce7 s1 = ce7.s1(i);
            TLObject c2 = s1.c2(s1.p3);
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
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, ui1Var, 2);
        }
    }
}
