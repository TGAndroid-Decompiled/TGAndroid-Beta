package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class ga4 {
    public final ArrayList a = new ArrayList();
    public final cu6 b = new cu6();
    public final cu6 c = new cu6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, ug7 ug7Var) {
        long B0 = ug7.B0(tL_message);
        this.a.add(ephemeralMessage);
        cu6 cu6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) cu6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            cu6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        cu6 cu6Var2 = this.c;
        ArrayList arrayList = (ArrayList) cu6Var2.f(B0);
        if (arrayList == null) {
            arrayList = ny6.q(cu6Var2, B0);
        }
        arrayList.add(ug7Var);
    }
}
