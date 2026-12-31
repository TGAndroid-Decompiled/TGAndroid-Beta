package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class eu9 implements Runnable {
    public final byte a;
    public final iu9 b;

    public eu9(iu9 iu9Var, byte b) {
        this.a = b;
        this.b = iu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iu9 iu9Var = this.b;
        switch (b) {
            case 0:
                qv9 qv9Var = iu9Var.Y;
                if (qv9Var != null && iu9Var.a0) {
                    iu9Var.a0 = false;
                    e11 e11Var = qv9Var.e;
                    Objects.requireNonNull(e11Var);
                    qv9Var.b.post(new n01(e11Var, (byte) 7));
                    return;
                } else if (!iu9Var.w && iu9Var.S != null && qv9Var == null) {
                    iu9Var.Y = new qv9(iu9Var.e, iu9Var.f, iu9Var.k(), new fx6(iu9Var, (byte) 24));
                    rv9 rv9Var = new rv9();
                    iu9Var.Z = rv9Var;
                    gu9 gu9Var = iu9Var.T;
                    if (gu9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = rv9Var.a;
                        if (!copyOnWriteArrayList.contains(gu9Var)) {
                            copyOnWriteArrayList.add(gu9Var);
                        }
                    }
                    iu9Var.Y.l(iu9Var.Z, null);
                    qv9 qv9Var2 = iu9Var.Y;
                    float f = iu9Var.K;
                    qv9Var2.getClass();
                    qv9Var2.b.post(new tu(qv9Var2, f, (byte) 6));
                    iu9Var.Y.k(a.o());
                    qv9 qv9Var3 = iu9Var.Y;
                    qv9Var3.getClass();
                    qv9Var3.b.post(new mu9(qv9Var3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                iu9Var.C(true);
                return;
            default:
                iu9Var.C(true);
                return;
        }
    }
}
