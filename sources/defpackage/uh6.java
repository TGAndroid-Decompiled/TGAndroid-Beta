package defpackage;

import java.util.ArrayList;
public final class uh6 implements Runnable {
    public final byte a;
    public final zh6 b;
    public final yh6 c;

    public uh6(zh6 zh6Var, yh6 yh6Var, byte b) {
        this.a = b;
        this.b = zh6Var;
        this.c = yh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yh6 yh6Var = this.c;
        zh6 zh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zh6Var.J;
                arrayList.remove(yh6Var);
                zh6Var.K.l(yh6Var.a);
                if (arrayList.isEmpty()) {
                    zh6.s();
                }
                yt7.e().k(286, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = zh6Var.J;
                arrayList2.remove(yh6Var);
                zh6Var.K.l(yh6Var.a);
                if (arrayList2.isEmpty()) {
                    zh6.s();
                }
                yt7.e().k(286, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = zh6Var.J;
                arrayList3.remove(yh6Var);
                zh6Var.K.l(yh6Var.a);
                if (arrayList3.isEmpty()) {
                    zh6.s();
                }
                yt7.e().k(286, new Object[0]);
                return;
        }
    }
}
