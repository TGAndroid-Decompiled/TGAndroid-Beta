package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class r74 {
    public final ArrayList a = new ArrayList();
    public final xo6 b = new xo6();
    public final xo6 c = new xo6();

    public final void a(tzb tzbVar, TLRPC.TL_message tL_message, xa7 xa7Var) {
        long E0 = xa7.E0(tL_message);
        this.a.add(tzbVar);
        xo6 xo6Var = this.b;
        rcd rcdVar = (rcd) xo6Var.f(E0);
        if (rcdVar == null) {
            rcdVar = new rcd();
            xo6Var.k(E0, rcdVar);
        }
        rcdVar.messages.add(tL_message);
        xo6 xo6Var2 = this.c;
        ArrayList arrayList = (ArrayList) xo6Var2.f(E0);
        if (arrayList == null) {
            arrayList = ss6.s(xo6Var2, E0);
        }
        arrayList.add(xa7Var);
    }
}
