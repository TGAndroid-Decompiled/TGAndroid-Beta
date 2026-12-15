package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ex6 implements Runnable {
    public final byte a;
    public final py6 b;
    public final ArrayList c;

    public ex6(py6 py6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = py6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        py6 py6Var = this.b;
        switch (b) {
            case 0:
                py6Var.getNotificationCenter().k(59, Long.valueOf(ab7.B0(((ab7) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    to6 to6Var = new to6();
                    to6 to6Var2 = new to6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            zl7.c((TLRPC.Message) arrayList.get(i), to6Var, to6Var2);
                        } catch (Exception e) {
                            py6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    py6Var.getMessagesStorage().N0(to6Var, to6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
        }
    }
}
