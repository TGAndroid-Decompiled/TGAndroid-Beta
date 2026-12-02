package defpackage;

import java.io.File;
public final class s30 implements Runnable {
    public final byte a;
    public final e40 b;
    public final c40 c;

    public s30(e40 e40Var, c40 c40Var, int i) {
        this.a = (byte) 4;
        this.b = e40Var;
        this.c = c40Var;
    }

    @Override
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                e40 e40Var = this.b;
                c40 c40Var = this.c;
                e40Var.g.J(c40Var.a, c40Var.b);
                return;
            case 1:
                e40 e40Var2 = this.b;
                c40 c40Var2 = this.c;
                aj2 aj2Var = e40Var2.g;
                long j = c40Var2.a;
                aj2Var.getClass();
                return;
            case 2:
                e40 e40Var3 = this.b;
                c40 c40Var3 = this.c;
                e40Var3.g.J(c40Var3.a, c40Var3.b);
                return;
            case 3:
                e40 e40Var4 = this.b;
                c40 c40Var4 = this.c;
                aj2 aj2Var2 = e40Var4.g;
                long j2 = c40Var4.a;
                aj2Var2.getClass();
                return;
            default:
                e40 e40Var5 = this.b;
                c40 c40Var5 = this.c;
                aj2 aj2Var3 = e40Var5.g;
                long j3 = c40Var5.a;
                synchronized (((r30) aj2Var3.c).c) {
                    file = (File) ((r30) aj2Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((r30) aj2Var3.c).a.post(new q30(aj2Var3, j3, (rr6) aj2Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public s30(e40 e40Var, c40 c40Var, long j, long j2, byte b) {
        this.a = b;
        this.b = e40Var;
        this.c = c40Var;
    }

    public s30(e40 e40Var, c40 c40Var, Exception exc) {
        this.a = (byte) 3;
        this.b = e40Var;
        this.c = c40Var;
    }
}
