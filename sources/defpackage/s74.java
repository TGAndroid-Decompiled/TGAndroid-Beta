package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class s74 {
    public final ArrayList a = new ArrayList();
    public final sp6 b = new sp6();
    public final sp6 c = new sp6();

    public final void a(k2c k2cVar, TLRPC.TL_message tL_message, dc7 dc7Var) {
        long E0 = dc7.E0(tL_message);
        this.a.add(k2cVar);
        sp6 sp6Var = this.b;
        kfd kfdVar = (kfd) sp6Var.f(E0);
        if (kfdVar == null) {
            kfdVar = new kfd();
            sp6Var.k(E0, kfdVar);
        }
        kfdVar.messages.add(tL_message);
        sp6 sp6Var2 = this.c;
        ArrayList arrayList = (ArrayList) sp6Var2.f(E0);
        if (arrayList == null) {
            arrayList = zt6.s(sp6Var2, E0);
        }
        arrayList.add(dc7Var);
    }
}
