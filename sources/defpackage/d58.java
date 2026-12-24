package defpackage;

import java.util.ArrayList;
public final class d58 implements Runnable {
    public final byte a;
    public final f58 b;

    public d58(f58 f58Var, byte b) {
        this.a = b;
        this.b = f58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f58 f58Var = this.b;
        switch (b) {
            case 0:
                f58Var.invalidate();
                f58Var.b();
                return;
            default:
                ArrayList arrayList = f58Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((cd9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
