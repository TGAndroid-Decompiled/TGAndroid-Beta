package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class lb4 {
    public final ArrayList a = new ArrayList();
    public final jv6 b = new jv6();
    public final jv6 c = new jv6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, qh7 qh7Var) {
        long E0 = qh7.E0(tL_message);
        this.a.add(ephemeralMessage);
        jv6 jv6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) jv6Var.f(E0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            jv6Var.k(E0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        jv6 jv6Var2 = this.c;
        ArrayList arrayList = (ArrayList) jv6Var2.f(E0);
        if (arrayList == null) {
            arrayList = jz6.r(jv6Var2, E0);
        }
        arrayList.add(qh7Var);
    }
}
