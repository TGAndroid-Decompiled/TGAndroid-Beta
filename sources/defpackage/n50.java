package defpackage;

import java.io.File;
public final class n50 implements Runnable {
    public final byte a;
    public final y50 b;
    public final v50 c;

    public n50(y50 y50Var, v50 v50Var, int i) {
        this.a = (byte) 4;
        this.b = y50Var;
        this.c = v50Var;
    }

    @Override
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                y50 y50Var = this.b;
                v50 v50Var = this.c;
                sa7 sa7Var = y50Var.g;
                long j = v50Var.a;
                sa7Var.getClass();
                return;
            case 1:
                y50 y50Var2 = this.b;
                v50 v50Var2 = this.c;
                y50Var2.g.y(v50Var2.a, v50Var2.b);
                return;
            case 2:
                y50 y50Var3 = this.b;
                v50 v50Var3 = this.c;
                y50Var3.g.y(v50Var3.a, v50Var3.b);
                return;
            case 3:
                y50 y50Var4 = this.b;
                v50 v50Var4 = this.c;
                sa7 sa7Var2 = y50Var4.g;
                long j2 = v50Var4.a;
                sa7Var2.getClass();
                return;
            default:
                y50 y50Var5 = this.b;
                v50 v50Var5 = this.c;
                sa7 sa7Var3 = y50Var5.g;
                long j3 = v50Var5.a;
                synchronized (((k50) sa7Var3.c).c) {
                    file = (File) ((k50) sa7Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((k50) sa7Var3.c).a.post(new j50(sa7Var3, j3, (e17) sa7Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public n50(y50 y50Var, v50 v50Var, long j, long j2, byte b) {
        this.a = b;
        this.b = y50Var;
        this.c = v50Var;
    }

    public n50(y50 y50Var, v50 v50Var, Exception exc) {
        this.a = (byte) 3;
        this.b = y50Var;
        this.c = v50Var;
    }
}
