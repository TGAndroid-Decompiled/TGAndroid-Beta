package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sw6 implements Runnable {
    public final byte a;
    public final dy6 b;
    public final ArrayList c;

    public sw6(dy6 dy6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = dy6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        dy6 dy6Var = this.b;
        switch (b) {
            case 0:
                dy6Var.getNotificationCenter().k(59, Long.valueOf(pa7.B0(((pa7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    wn6 wn6Var = new wn6();
                    wn6 wn6Var2 = new wn6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            ml7.c((TLRPC.Message) arrayList.get(i), wn6Var, wn6Var2);
                        } catch (Exception e) {
                            dy6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    dy6Var.getMessagesStorage().L0(wn6Var, wn6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }
}
