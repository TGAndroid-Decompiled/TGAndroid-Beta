package defpackage;

import java.io.File;
public final class f40 implements Runnable {
    public final byte a;
    public final q40 b;
    public final n40 c;

    public f40(q40 q40Var, n40 n40Var, int i) {
        this.a = (byte) 4;
        this.b = q40Var;
        this.c = n40Var;
    }

    @Override
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                q40 q40Var = this.b;
                n40 n40Var = this.c;
                vj2 vj2Var = q40Var.g;
                long j = n40Var.a;
                vj2Var.getClass();
                return;
            case 1:
                q40 q40Var2 = this.b;
                n40 n40Var2 = this.c;
                q40Var2.g.F(n40Var2.a, n40Var2.b);
                return;
            case 2:
                q40 q40Var3 = this.b;
                n40 n40Var3 = this.c;
                q40Var3.g.F(n40Var3.a, n40Var3.b);
                return;
            case 3:
                q40 q40Var4 = this.b;
                n40 n40Var4 = this.c;
                vj2 vj2Var2 = q40Var4.g;
                long j2 = n40Var4.a;
                vj2Var2.getClass();
                return;
            default:
                q40 q40Var5 = this.b;
                n40 n40Var5 = this.c;
                vj2 vj2Var3 = q40Var5.g;
                long j3 = n40Var5.a;
                synchronized (((b40) vj2Var3.c).c) {
                    file = (File) ((b40) vj2Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((b40) vj2Var3.c).a.post(new a40(vj2Var3, j3, (du6) vj2Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public f40(q40 q40Var, n40 n40Var, long j, long j2, byte b) {
        this.a = b;
        this.b = q40Var;
        this.c = n40Var;
    }

    public f40(q40 q40Var, n40 n40Var, Exception exc) {
        this.a = (byte) 3;
        this.b = q40Var;
        this.c = n40Var;
    }
}
