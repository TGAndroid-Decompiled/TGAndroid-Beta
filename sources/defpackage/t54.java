package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class t54 {
    public final ArrayList a = new ArrayList();
    public final gl6 b = new gl6();
    public final gl6 c = new gl6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, a87 a87Var) {
        long B0 = a87.B0(tL_message);
        this.a.add(ephemeralMessage);
        gl6 gl6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) gl6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            gl6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        gl6 gl6Var2 = this.c;
        ArrayList arrayList = (ArrayList) gl6Var2.f(B0);
        if (arrayList == null) {
            arrayList = of4.t(gl6Var2, B0);
        }
        arrayList.add(a87Var);
    }
}
