package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class i74 {
    public final ArrayList a = new ArrayList();
    public final ro6 b = new ro6();
    public final ro6 c = new ro6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, xa7 xa7Var) {
        long B0 = xa7.B0(tL_message);
        this.a.add(ephemeralMessage);
        ro6 ro6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) ro6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            ro6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        ro6 ro6Var2 = this.c;
        ArrayList arrayList = (ArrayList) ro6Var2.f(B0);
        if (arrayList == null) {
            arrayList = go4.s(ro6Var2, B0);
        }
        arrayList.add(xa7Var);
    }
}
