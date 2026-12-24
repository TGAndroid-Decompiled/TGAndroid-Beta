package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class i47 implements Runnable {
    public final byte a;
    public final x57 b;
    public final ArrayList c;

    public i47(x57 x57Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                x57Var.getNotificationCenter().k(59, Long.valueOf(fi7.E0(((fi7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    mv6 mv6Var = new mv6();
                    mv6 mv6Var2 = new mv6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            et7.c((TLRPC.Message) arrayList.get(i), mv6Var, mv6Var2);
                        } catch (Exception e) {
                            x57Var.getMessagesStorage().p(e, true);
                        }
                    }
                    x57Var.getMessagesStorage().N0(mv6Var, mv6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
        }
    }
}
