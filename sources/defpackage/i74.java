package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class i74 {
    public final ArrayList a = new ArrayList();
    public final kp6 b = new kp6();
    public final kp6 c = new kp6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, fc7 fc7Var) {
        long E0 = fc7.E0(tL_message);
        this.a.add(ephemeralMessage);
        kp6 kp6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) kp6Var.f(E0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            kp6Var.k(E0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        kp6 kp6Var2 = this.c;
        ArrayList arrayList = (ArrayList) kp6Var2.f(E0);
        if (arrayList == null) {
            arrayList = ho4.s(kp6Var2, E0);
        }
        arrayList.add(fc7Var);
    }
}
