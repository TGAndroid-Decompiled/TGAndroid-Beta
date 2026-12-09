package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i44 {
    public final ArrayList a = new ArrayList();
    public final a54 b;

    public i44(a54 a54Var) {
        this.b = a54Var;
    }

    public final void a(String str, boolean z) {
        a54 a54Var = this.b;
        int i = a54Var.d1;
        String y = bh4.y("gif_search_", str, "_");
        if (!z || !a54Var.m0.containsKey(y)) {
            String str2 = str;
            ek1 ek1Var = new ek1(this, str2, z, y, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(y);
                ml7.a0(i).N(y, ek1Var);
                return;
            }
            xi7 s1 = xi7.s1(i);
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
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, ek1Var, 2);
        }
    }
}
