package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class k74 {
    public final ArrayList a = new ArrayList();
    public final to6 b = new to6();
    public final to6 c = new to6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, ab7 ab7Var) {
        long B0 = ab7.B0(tL_message);
        this.a.add(ephemeralMessage);
        to6 to6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) to6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            to6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        to6 to6Var2 = this.c;
        ArrayList arrayList = (ArrayList) to6Var2.f(B0);
        if (arrayList == null) {
            arrayList = io4.s(to6Var2, B0);
        }
        arrayList.add(ab7Var);
    }
}
