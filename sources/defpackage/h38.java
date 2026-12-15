package defpackage;

import java.util.ArrayList;
public final class h38 implements Runnable {
    public final byte a;
    public final j38 b;

    public h38(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.invalidate();
                j38Var.b();
                return;
            default:
                ArrayList arrayList = j38Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ab9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
