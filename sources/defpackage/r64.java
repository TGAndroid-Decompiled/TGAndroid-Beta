package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class r64 {
    public final ArrayList a = new ArrayList();
    public final qm6 b = new qm6();
    public final qm6 c = new qm6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, k97 k97Var) {
        long B0 = k97.B0(tL_message);
        this.a.add(ephemeralMessage);
        qm6 qm6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) qm6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            qm6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        qm6 qm6Var2 = this.c;
        ArrayList arrayList = (ArrayList) qm6Var2.f(B0);
        if (arrayList == null) {
            arrayList = xg4.s(qm6Var2, B0);
        }
        arrayList.add(k97Var);
    }
}
