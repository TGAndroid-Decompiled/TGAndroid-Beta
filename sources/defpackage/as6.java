package defpackage;

import java.security.MessageDigest;
import java.util.Arrays;
public final class as6 implements Runnable {
    public final byte a;
    public final ds6 b;
    public final bs6 c;
    public final byte[] d;

    public as6(ds6 ds6Var, bs6 bs6Var, byte[] bArr, byte b) {
        this.a = b;
        this.b = ds6Var;
        this.c = bs6Var;
        this.d = bArr;
    }

    private final void a() {
        byte[] bArr;
        ds6 ds6Var = this.b;
        bs6 bs6Var = this.c;
        byte[] bArr2 = this.d;
        synchronized (ds6Var) {
            if (!bs6Var.e) {
                return;
            }
            byte[] bArr3 = (byte[]) ds6Var.p.get(Long.valueOf(bs6Var.c));
            try {
                bArr = MessageDigest.getInstance("SHA-256").digest(bArr2);
            } catch (Exception unused) {
                bArr = new byte[0];
            }
            if (!Arrays.equals(bArr3, bArr)) {
                ds6Var.k = false;
                ds6Var.d(bs6Var, "RETRY_CDN_HASH");
                return;
            }
            ds6Var.m(bs6Var, bArr2);
        }
    }

    private final void b() {
        ds6 ds6Var = this.b;
        bs6 bs6Var = this.c;
        byte[] bArr = this.d;
        synchronized (ds6Var) {
            if (bs6Var.e) {
                ds6Var.i(bs6Var, bArr, false);
            }
        }
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                b();
                return;
            default:
                ds6 ds6Var = this.b;
                bs6 bs6Var = this.c;
                byte[] bArr = this.d;
                synchronized (ds6Var) {
                    if (bs6Var.e) {
                        ds6Var.i(bs6Var, bArr, true);
                    }
                }
                return;
        }
    }
}
