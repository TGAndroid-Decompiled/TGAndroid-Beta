package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class n64 {
    public final ArrayList a = new ArrayList();
    public final lm6 b = new lm6();
    public final lm6 c = new lm6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, e97 e97Var) {
        long B0 = e97.B0(tL_message);
        this.a.add(ephemeralMessage);
        lm6 lm6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) lm6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            lm6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        lm6 lm6Var2 = this.c;
        ArrayList arrayList = (ArrayList) lm6Var2.f(B0);
        if (arrayList == null) {
            arrayList = tg4.t(lm6Var2, B0);
        }
        arrayList.add(e97Var);
    }
}
