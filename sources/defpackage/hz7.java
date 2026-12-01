package defpackage;

import java.util.ArrayList;
public final class hz7 implements Runnable {
    public final byte a;
    public final jz7 b;

    public hz7(jz7 jz7Var, byte b) {
        this.a = b;
        this.b = jz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jz7 jz7Var = this.b;
        switch (b) {
            case 0:
                jz7Var.invalidate();
                jz7Var.b();
                return;
            default:
                ArrayList arrayList = jz7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((t69) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}
