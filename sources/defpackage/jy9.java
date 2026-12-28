package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class jy9 implements Runnable {
    public final byte a;
    public final ny9 b;

    public jy9(ny9 ny9Var, byte b) {
        this.a = b;
        this.b = ny9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ny9 ny9Var = this.b;
        switch (b) {
            case 0:
                wz9 wz9Var = ny9Var.Y;
                if (wz9Var != null && ny9Var.a0) {
                    ny9Var.a0 = false;
                    o11 o11Var = wz9Var.e;
                    Objects.requireNonNull(o11Var);
                    wz9Var.b.post(new x01(o11Var, (byte) 7));
                    return;
                } else if (!ny9Var.w && ny9Var.S != null && wz9Var == null) {
                    ny9Var.Y = new wz9(ny9Var.e, ny9Var.f, ny9Var.k(), new f98(ny9Var, (byte) 18));
                    xz9 xz9Var = new xz9();
                    ny9Var.Z = xz9Var;
                    ly9 ly9Var = ny9Var.T;
                    if (ly9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = xz9Var.a;
                        if (!copyOnWriteArrayList.contains(ly9Var)) {
                            copyOnWriteArrayList.add(ly9Var);
                        }
                    }
                    ny9Var.Y.l(ny9Var.Z, null);
                    wz9 wz9Var2 = ny9Var.Y;
                    float f = ny9Var.K;
                    wz9Var2.getClass();
                    wz9Var2.b.post(new su(wz9Var2, f, (byte) 6));
                    ny9Var.Y.k(a.o());
                    wz9 wz9Var3 = ny9Var.Y;
                    wz9Var3.getClass();
                    wz9Var3.b.post(new ry9(wz9Var3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                ny9Var.C(true);
                return;
            default:
                ny9Var.C(true);
                return;
        }
    }
}
