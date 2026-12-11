package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class t64 {
    public final ArrayList a = new ArrayList();
    public final vn6 b = new vn6();
    public final vn6 c = new vn6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, ca7 ca7Var) {
        long B0 = ca7.B0(tL_message);
        this.a.add(ephemeralMessage);
        vn6 vn6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) vn6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            vn6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        vn6 vn6Var2 = this.c;
        ArrayList arrayList = (ArrayList) vn6Var2.f(B0);
        if (arrayList == null) {
            arrayList = ah4.s(vn6Var2, B0);
        }
        arrayList.add(ca7Var);
    }
}
