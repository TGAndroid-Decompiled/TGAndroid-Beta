package defpackage;

import java.io.File;
public final class p50 implements Runnable {
    public final byte a;
    public final a60 b;
    public final x50 c;

    public p50(a60 a60Var, x50 x50Var, int i) {
        this.a = (byte) 4;
        this.b = a60Var;
        this.c = x50Var;
    }

    @Override
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                a60 a60Var = this.b;
                x50 x50Var = this.c;
                la7 la7Var = a60Var.g;
                long j = x50Var.a;
                la7Var.getClass();
                return;
            case 1:
                a60 a60Var2 = this.b;
                x50 x50Var2 = this.c;
                a60Var2.g.C(x50Var2.a, x50Var2.b);
                return;
            case 2:
                a60 a60Var3 = this.b;
                x50 x50Var3 = this.c;
                a60Var3.g.C(x50Var3.a, x50Var3.b);
                return;
            case 3:
                a60 a60Var4 = this.b;
                x50 x50Var4 = this.c;
                la7 la7Var2 = a60Var4.g;
                long j2 = x50Var4.a;
                la7Var2.getClass();
                return;
            default:
                a60 a60Var5 = this.b;
                x50 x50Var5 = this.c;
                la7 la7Var3 = a60Var5.g;
                long j3 = x50Var5.a;
                synchronized (((m50) la7Var3.c).c) {
                    file = (File) ((m50) la7Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((m50) la7Var3.c).a.post(new l50(la7Var3, j3, (w07) la7Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public p50(a60 a60Var, x50 x50Var, long j, long j2, byte b) {
        this.a = b;
        this.b = a60Var;
        this.c = x50Var;
    }

    public p50(a60 a60Var, x50 x50Var, Exception exc) {
        this.a = (byte) 3;
        this.b = a60Var;
        this.c = x50Var;
    }
}
