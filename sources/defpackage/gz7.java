package defpackage;

import java.util.ArrayList;
public final class gz7 implements Runnable {
    public final byte a;
    public final iz7 b;

    public gz7(iz7 iz7Var, byte b) {
        this.a = b;
        this.b = iz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iz7 iz7Var = this.b;
        switch (b) {
            case 0:
                iz7Var.invalidate();
                iz7Var.b();
                return;
            default:
                ArrayList arrayList = iz7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((r69) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}
