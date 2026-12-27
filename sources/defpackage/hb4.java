package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class hb4 {
    public final ArrayList a = new ArrayList();
    public final fv6 b = new fv6();
    public final fv6 c = new fv6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, vh7 vh7Var) {
        long E0 = vh7.E0(tL_message);
        this.a.add(ephemeralMessage);
        fv6 fv6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) fv6Var.f(E0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            fv6Var.k(E0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        fv6 fv6Var2 = this.c;
        ArrayList arrayList = (ArrayList) fv6Var2.f(E0);
        if (arrayList == null) {
            arrayList = qz6.r(fv6Var2, E0);
        }
        arrayList.add(vh7Var);
    }
}
