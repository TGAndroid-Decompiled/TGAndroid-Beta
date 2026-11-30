package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ft6 implements Runnable {
    public final byte a;
    public final qu6 b;
    public final ArrayList c;

    public ft6(qu6 qu6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qu6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        qu6 qu6Var = this.b;
        switch (b) {
            case 0:
                qu6Var.getNotificationCenter().k(57, Long.valueOf(a77.B0(((a77) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ik6 ik6Var = new ik6();
                    ik6 ik6Var2 = new ik6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            uh7.c((TLRPC.Message) arrayList.get(i), ik6Var, ik6Var2);
                        } catch (Exception e) {
                            qu6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    qu6Var.getMessagesStorage().K0(ik6Var, ik6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
        }
    }
}
