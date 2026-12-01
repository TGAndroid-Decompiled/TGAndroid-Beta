package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class s54 {
    public final ArrayList a = new ArrayList();
    public final fl6 b = new fl6();
    public final fl6 c = new fl6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, z77 z77Var) {
        long B0 = z77.B0(tL_message);
        this.a.add(ephemeralMessage);
        fl6 fl6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) fl6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            fl6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        fl6 fl6Var2 = this.c;
        ArrayList arrayList = (ArrayList) fl6Var2.f(B0);
        if (arrayList == null) {
            arrayList = nf4.t(fl6Var2, B0);
        }
        arrayList.add(z77Var);
    }
}
