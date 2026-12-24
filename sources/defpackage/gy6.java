package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gy6 implements Runnable {
    public final byte a;
    public final uz6 b;
    public final ArrayList c;

    public gy6(uz6 uz6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6Var.getNotificationCenter().k(59, Long.valueOf(fc7.E0(((fc7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    kp6 kp6Var = new kp6();
                    kp6 kp6Var2 = new kp6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            en7.c((TLRPC.Message) arrayList.get(i), kp6Var, kp6Var2);
                        } catch (Exception e) {
                            uz6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    uz6Var.getMessagesStorage().N0(kp6Var, kp6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
