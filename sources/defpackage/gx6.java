package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gx6 implements Runnable {
    public final byte a;
    public final sy6 b;
    public final ArrayList c;

    public gx6(sy6 sy6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                sy6Var.getNotificationCenter().k(59, Long.valueOf(xa7.E0(((xa7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    xo6 xo6Var = new xo6();
                    xo6 xo6Var2 = new xo6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            xl7.c((TLRPC.Message) arrayList.get(i), xo6Var, xo6Var2);
                        } catch (Exception e) {
                            sy6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    sy6Var.getMessagesStorage().O0(xo6Var, xo6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
