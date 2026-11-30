package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class u44 {
    public final ArrayList a = new ArrayList();
    public final ej6 b = new ej6();
    public final ej6 c = new ej6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, y57 y57Var) {
        long B0 = y57.B0(tL_message);
        this.a.add(ephemeralMessage);
        ej6 ej6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) ej6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            ej6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        ej6 ej6Var2 = this.c;
        ArrayList arrayList = (ArrayList) ej6Var2.f(B0);
        if (arrayList == null) {
            arrayList = me4.s(ej6Var2, B0);
        }
        arrayList.add(y57Var);
    }
}
