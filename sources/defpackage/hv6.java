package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hv6 implements Runnable {
    public final byte a;
    public final sw6 b;
    public final ArrayList c;

    public hv6(sw6 sw6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = sw6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        sw6 sw6Var = this.b;
        switch (b) {
            case 0:
                sw6Var.getNotificationCenter().k(59, Long.valueOf(e97.B0(((e97) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    lm6 lm6Var = new lm6();
                    lm6 lm6Var2 = new lm6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            ak7.c((TLRPC.Message) arrayList.get(i), lm6Var, lm6Var2);
                        } catch (Exception e) {
                            sw6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    sw6Var.getMessagesStorage().L0(lm6Var, lm6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
        }
    }
}
