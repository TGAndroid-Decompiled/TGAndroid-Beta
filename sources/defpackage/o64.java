package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class o64 {
    public final ArrayList a = new ArrayList();
    public final bm6 b = new bm6();
    public final bm6 c = new bm6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, u87 u87Var) {
        long B0 = u87.B0(tL_message);
        this.a.add(ephemeralMessage);
        bm6 bm6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) bm6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            bm6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        bm6 bm6Var2 = this.c;
        ArrayList arrayList = (ArrayList) bm6Var2.f(B0);
        if (arrayList == null) {
            arrayList = en4.s(bm6Var2, B0);
        }
        arrayList.add(u87Var);
    }
}
