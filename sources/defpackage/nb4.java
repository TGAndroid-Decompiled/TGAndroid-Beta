package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class nb4 {
    public final ArrayList a = new ArrayList();
    public final mv6 b = new mv6();
    public final mv6 c = new mv6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, fi7 fi7Var) {
        long E0 = fi7.E0(tL_message);
        this.a.add(ephemeralMessage);
        mv6 mv6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) mv6Var.f(E0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            mv6Var.k(E0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        mv6 mv6Var2 = this.c;
        ArrayList arrayList = (ArrayList) mv6Var2.f(E0);
        if (arrayList == null) {
            arrayList = yz6.q(mv6Var2, E0);
        }
        arrayList.add(fi7Var);
    }
}
