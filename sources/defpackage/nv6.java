package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nv6 implements Runnable {
    public final byte a;
    public final yw6 b;
    public final ArrayList c;

    public nv6(yw6 yw6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yw6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        yw6 yw6Var = this.b;
        switch (b) {
            case 0:
                yw6Var.getNotificationCenter().k(59, Long.valueOf(k97.B0(((k97) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    qm6 qm6Var = new qm6();
                    qm6 qm6Var2 = new qm6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            gk7.c((TLRPC.Message) arrayList.get(i), qm6Var, qm6Var2);
                        } catch (Exception e) {
                            yw6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    yw6Var.getMessagesStorage().L0(qm6Var, qm6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }
}
