package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fx6 implements Runnable {
    public final byte a;
    public final qy6 b;
    public final ArrayList c;

    public fx6(qy6 qy6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qy6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        qy6 qy6Var = this.b;
        switch (b) {
            case 0:
                qy6Var.getNotificationCenter().k(59, Long.valueOf(bb7.B0(((bb7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    uo6 uo6Var = new uo6();
                    uo6 uo6Var2 = new uo6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            am7.c((TLRPC.Message) arrayList.get(i), uo6Var, uo6Var2);
                        } catch (Exception e) {
                            qy6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    qy6Var.getMessagesStorage().N0(uo6Var, uo6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
        }
    }
}
