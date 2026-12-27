package defpackage;

import java.util.ArrayList;
public final class hx2 extends f6f {
    public final byte b;

    public hx2(String str, z5f z5fVar, int i, byte b) {
        super(str, z5fVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        z5f z5fVar = this.a;
        switch (b) {
            case 0:
                try {
                    z5fVar.b();
                    return;
                } catch (a6f e) {
                    mq4 mq4Var = z5fVar.d;
                    mq4Var.d(e);
                    ArrayList arrayList = (ArrayList) mq4Var.q();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        qf5 qf5Var = (qf5) obj;
                        try {
                            try {
                                an.h3(new n27(qf5Var.c, (z5f) mq4Var.b, qf5Var.a, "connect error: ".concat(rf5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            qf5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                z5fVar.d();
                return;
        }
    }
}
