package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gw6 implements Runnable {
    public final byte a;
    public final rx6 b;
    public final ArrayList c;

    public gw6(rx6 rx6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rx6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        rx6 rx6Var = this.b;
        switch (b) {
            case 0:
                rx6Var.getNotificationCenter().k(59, Long.valueOf(ca7.B0(((ca7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    vn6 vn6Var = new vn6();
                    vn6 vn6Var2 = new vn6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            zk7.c((TLRPC.Message) arrayList.get(i), vn6Var, vn6Var2);
                        } catch (Exception e) {
                            rx6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    rx6Var.getMessagesStorage().L0(vn6Var, vn6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }
}
