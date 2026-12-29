package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class my6 implements Runnable {
    public final byte a;
    public final zz6 b;
    public final ArrayList c;

    public my6(zz6 zz6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zz6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        zz6 zz6Var = this.b;
        switch (b) {
            case 0:
                zz6Var.getNotificationCenter().k(59, Long.valueOf(dc7.E0(((dc7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    sp6 sp6Var = new sp6();
                    sp6 sp6Var2 = new sp6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            cn7.c((TLRPC.Message) arrayList.get(i), sp6Var, sp6Var2);
                        } catch (Exception e) {
                            zz6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    zz6Var.getMessagesStorage().P0(sp6Var, sp6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }
}
