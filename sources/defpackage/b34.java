package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b34 {
    public final ArrayList a = new ArrayList();
    public final t34 b;

    public b34(t34 t34Var) {
        this.b = t34Var;
    }

    public final void a(String str, boolean z) {
        t34 t34Var = this.b;
        int i = t34Var.d1;
        String y = te4.y("gif_search_", str, "_");
        if (!z || !t34Var.m0.containsKey(y)) {
            String str2 = str;
            sj1 sj1Var = new sj1(this, str2, z, y, (byte) 5);
            ArrayList arrayList = this.a;
            if (z) {
                arrayList.add(y);
                nh7.a0(i).N(y, sj1Var);
                return;
            }
            ye7 t1 = ye7.t1(i);
            TLObject d2 = t1.d2(t1.p3);
            if (!(d2 instanceof TLRPC.User)) {
                return;
            }
            arrayList.add(y);
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tL_messages_getInlineBotResults.query = str2;
            tL_messages_getInlineBotResults.bot = t1.r1((TLRPC.User) d2);
            tL_messages_getInlineBotResults.offset = "";
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, sj1Var, 2);
        }
    }
}
