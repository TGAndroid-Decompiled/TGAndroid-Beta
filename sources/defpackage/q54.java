package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class q54 {
    public final ArrayList a = new ArrayList();
    public final zj6 b = new zj6();
    public final zj6 c = new zj6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, s67 s67Var) {
        long B0 = s67.B0(tL_message);
        this.a.add(ephemeralMessage);
        zj6 zj6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) zj6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            zj6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        zj6 zj6Var2 = this.c;
        ArrayList arrayList = (ArrayList) zj6Var2.f(B0);
        if (arrayList == null) {
            arrayList = te4.s(zj6Var2, B0);
        }
        arrayList.add(s67Var);
    }
}
