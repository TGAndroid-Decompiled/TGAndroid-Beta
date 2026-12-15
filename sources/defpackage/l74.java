package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class l74 {
    public final ArrayList a = new ArrayList();
    public final wo6 b = new wo6();
    public final wo6 c = new wo6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, db7 db7Var) {
        long B0 = db7.B0(tL_message);
        this.a.add(ephemeralMessage);
        wo6 wo6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) wo6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            wo6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        wo6 wo6Var2 = this.c;
        ArrayList arrayList = (ArrayList) wo6Var2.f(B0);
        if (arrayList == null) {
            arrayList = jo4.s(wo6Var2, B0);
        }
        arrayList.add(db7Var);
    }
}
