package defpackage;

import java.util.ArrayList;
public final class vh6 implements Runnable {
    public final byte a;
    public final zh6 b;
    public final ArrayList c;

    public vh6(zh6 zh6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zh6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        zh6 zh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = zh6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    yh6 yh6Var = (yh6) arrayList2.get(i);
                    zh6Var.a.k(yh6Var.a, yh6Var);
                }
                ul.e3(new vh6(zh6Var, arrayList, (byte) 1));
                return;
            default:
                zh6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    yh6 yh6Var2 = (yh6) arrayList.get(i2);
                    zh6Var.K.k(yh6Var2.a, yh6Var2);
                }
                zh6.q();
                yt7.e().k(286, new Object[0]);
                return;
        }
    }
}
