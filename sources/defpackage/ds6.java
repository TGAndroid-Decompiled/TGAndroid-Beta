package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ds6 implements Runnable {
    public final byte a;
    public final ot6 b;
    public final ArrayList c;

    public ds6(ot6 ot6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ot6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ot6 ot6Var = this.b;
        switch (b) {
            case 0:
                ot6Var.getNotificationCenter().k(57, Long.valueOf(y57.B0(((y57) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ej6 ej6Var = new ej6();
                    ej6 ej6Var2 = new ej6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            rg7.c((TLRPC.Message) arrayList.get(i), ej6Var, ej6Var2);
                        } catch (Exception e) {
                            ot6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    ot6Var.getMessagesStorage().K0(ej6Var, ej6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
        }
    }
}
