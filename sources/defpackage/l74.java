package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class l74 {
    public final ArrayList a = new ArrayList();
    public final uo6 b = new uo6();
    public final uo6 c = new uo6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, bb7 bb7Var) {
        long B0 = bb7.B0(tL_message);
        this.a.add(ephemeralMessage);
        uo6 uo6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) uo6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            uo6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        uo6 uo6Var2 = this.c;
        ArrayList arrayList = (ArrayList) uo6Var2.f(B0);
        if (arrayList == null) {
            arrayList = jo4.s(uo6Var2, B0);
        }
        arrayList.add(bb7Var);
    }
}
