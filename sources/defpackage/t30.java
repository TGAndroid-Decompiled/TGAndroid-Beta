package defpackage;

import java.io.File;
public final class t30 implements Runnable {
    public final byte a;
    public final f40 b;
    public final d40 c;

    public t30(f40 f40Var, d40 d40Var, int i) {
        this.a = (byte) 4;
        this.b = f40Var;
        this.c = d40Var;
    }

    @Override
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                f40 f40Var = this.b;
                d40 d40Var = this.c;
                f40Var.g.J(d40Var.a, d40Var.b);
                return;
            case 1:
                f40 f40Var2 = this.b;
                d40 d40Var2 = this.c;
                aj2 aj2Var = f40Var2.g;
                long j = d40Var2.a;
                aj2Var.getClass();
                return;
            case 2:
                f40 f40Var3 = this.b;
                d40 d40Var3 = this.c;
                f40Var3.g.J(d40Var3.a, d40Var3.b);
                return;
            case 3:
                f40 f40Var4 = this.b;
                d40 d40Var4 = this.c;
                aj2 aj2Var2 = f40Var4.g;
                long j2 = d40Var4.a;
                aj2Var2.getClass();
                return;
            default:
                f40 f40Var5 = this.b;
                d40 d40Var5 = this.c;
                aj2 aj2Var3 = f40Var5.g;
                long j3 = d40Var5.a;
                synchronized (((s30) aj2Var3.c).c) {
                    file = (File) ((s30) aj2Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((s30) aj2Var3.c).a.post(new r30(aj2Var3, j3, (cs6) aj2Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public t30(f40 f40Var, d40 d40Var, long j, long j2, byte b) {
        this.a = b;
        this.b = f40Var;
        this.c = d40Var;
    }

    public t30(f40 f40Var, d40 d40Var, Exception exc) {
        this.a = (byte) 3;
        this.b = f40Var;
        this.c = d40Var;
    }
}
