package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class v64 {
    public final ArrayList a = new ArrayList();
    public final wn6 b = new wn6();
    public final wn6 c = new wn6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, pa7 pa7Var) {
        long B0 = pa7.B0(tL_message);
        this.a.add(ephemeralMessage);
        wn6 wn6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) wn6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            wn6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        wn6 wn6Var2 = this.c;
        ArrayList arrayList = (ArrayList) wn6Var2.f(B0);
        if (arrayList == null) {
            arrayList = bh4.s(wn6Var2, B0);
        }
        arrayList.add(pa7Var);
    }
}
