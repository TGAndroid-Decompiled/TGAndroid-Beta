package defpackage;

import java.io.File;
public final class f40 implements Runnable {
    public final byte a;
    public final p40 b;
    public final n40 c;

    public f40(p40 p40Var, n40 n40Var, int i) {
        this.a = (byte) 4;
        this.b = p40Var;
        this.c = n40Var;
    }

    @Override
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                p40 p40Var = this.b;
                n40 n40Var = this.c;
                jj2 jj2Var = p40Var.g;
                long j = n40Var.a;
                jj2Var.getClass();
                return;
            case 1:
                p40 p40Var2 = this.b;
                n40 n40Var2 = this.c;
                p40Var2.g.G(n40Var2.a, n40Var2.b);
                return;
            case 2:
                p40 p40Var3 = this.b;
                n40 n40Var3 = this.c;
                p40Var3.g.G(n40Var3.a, n40Var3.b);
                return;
            case 3:
                p40 p40Var4 = this.b;
                n40 n40Var4 = this.c;
                jj2 jj2Var2 = p40Var4.g;
                long j2 = n40Var4.a;
                jj2Var2.getClass();
                return;
            default:
                p40 p40Var5 = this.b;
                n40 n40Var5 = this.c;
                jj2 jj2Var3 = p40Var5.g;
                long j3 = n40Var5.a;
                synchronized (((b40) jj2Var3.c).c) {
                    file = (File) ((b40) jj2Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((b40) jj2Var3.c).a.post(new a40(jj2Var3, j3, (ft6) jj2Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public f40(p40 p40Var, n40 n40Var, long j, long j2, byte b) {
        this.a = b;
        this.b = p40Var;
        this.c = n40Var;
    }

    public f40(p40 p40Var, n40 n40Var, Exception exc) {
        this.a = (byte) 3;
        this.b = p40Var;
        this.c = n40Var;
    }
}
