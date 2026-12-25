package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u37 implements Runnable {
    public final byte a;
    public final i57 b;
    public final ArrayList c;

    public u37(i57 i57Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = i57Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        i57 i57Var = this.b;
        switch (b) {
            case 0:
                i57Var.getNotificationCenter().k(59, Long.valueOf(qh7.E0(((qh7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    jv6 jv6Var = new jv6();
                    jv6 jv6Var2 = new jv6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            qs7.c((TLRPC.Message) arrayList.get(i), jv6Var, jv6Var2);
                        } catch (Exception e) {
                            i57Var.getMessagesStorage().p(e, true);
                        }
                    }
                    i57Var.getMessagesStorage().N0(jv6Var, jv6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }
}
