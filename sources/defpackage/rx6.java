package defpackage;

import java.security.MessageDigest;
import java.util.Arrays;
public final class rx6 implements Runnable {
    public final byte a;
    public final ux6 b;
    public final sx6 c;
    public final byte[] d;

    public rx6(ux6 ux6Var, sx6 sx6Var, byte[] bArr, byte b) {
        this.a = b;
        this.b = ux6Var;
        this.c = sx6Var;
        this.d = bArr;
    }

    private final void a() {
        byte[] bArr;
        ux6 ux6Var = this.b;
        sx6 sx6Var = this.c;
        byte[] bArr2 = this.d;
        synchronized (ux6Var) {
            if (!sx6Var.e) {
                return;
            }
            byte[] bArr3 = (byte[]) ux6Var.p.get(Long.valueOf(sx6Var.c));
            try {
                bArr = MessageDigest.getInstance("SHA-256").digest(bArr2);
            } catch (Exception unused) {
                bArr = new byte[0];
            }
            if (!Arrays.equals(bArr3, bArr)) {
                ux6Var.k = false;
                ux6Var.d(sx6Var, "RETRY_CDN_HASH");
                return;
            }
            ux6Var.m(sx6Var, bArr2);
        }
    }

    private final void b() {
        ux6 ux6Var = this.b;
        sx6 sx6Var = this.c;
        byte[] bArr = this.d;
        synchronized (ux6Var) {
            if (sx6Var.e) {
                ux6Var.i(sx6Var, bArr, false);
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
                ux6 ux6Var = this.b;
                sx6 sx6Var = this.c;
                byte[] bArr = this.d;
                synchronized (ux6Var) {
                    if (sx6Var.e) {
                        ux6Var.i(sx6Var, bArr, true);
                    }
                }
                return;
        }
    }
}
