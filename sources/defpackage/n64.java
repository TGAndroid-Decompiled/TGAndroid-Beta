package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class n64 {
    public final ArrayList a = new ArrayList();
    public final am6 b = new am6();
    public final am6 c = new am6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, t87 t87Var) {
        long B0 = t87.B0(tL_message);
        this.a.add(ephemeralMessage);
        am6 am6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) am6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            am6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        am6 am6Var2 = this.c;
        ArrayList arrayList = (ArrayList) am6Var2.f(B0);
        if (arrayList == null) {
            arrayList = jg4.s(am6Var2, B0);
        }
        arrayList.add(t87Var);
    }
}
