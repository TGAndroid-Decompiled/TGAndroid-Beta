package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class qd2 implements Runnable {
    public final byte a;
    public final rd2 b;
    public final String c;

    public qd2(rd2 rd2Var, String str, byte b) {
        this.a = b;
        this.b = rd2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                rd2 rd2Var = this.b;
                String str = this.c;
                rd2Var.getClass();
                cm.f3(new qd2(rd2Var, str, (byte) 1));
                return;
            default:
                rd2 rd2Var2 = this.b;
                String str2 = this.c;
                rd2Var2.f = null;
                Utilities.g.b(new hq1(rd2Var2, str2, new ArrayList(rd2Var2.h.w), (byte) 14));
                return;
        }
    }
}
