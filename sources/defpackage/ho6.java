package defpackage;

import java.security.MessageDigest;
import java.util.Arrays;
public final class ho6 implements Runnable {
    public final byte a;
    public final ko6 b;
    public final io6 c;
    public final byte[] d;

    public ho6(ko6 ko6Var, io6 io6Var, byte[] bArr, byte b) {
        this.a = b;
        this.b = ko6Var;
        this.c = io6Var;
        this.d = bArr;
    }

    private final void a() {
        byte[] bArr;
        ko6 ko6Var = this.b;
        io6 io6Var = this.c;
        byte[] bArr2 = this.d;
        synchronized (ko6Var) {
            if (!io6Var.e) {
                return;
            }
            byte[] bArr3 = (byte[]) ko6Var.p.get(Long.valueOf(io6Var.c));
            try {
                bArr = MessageDigest.getInstance("SHA-256").digest(bArr2);
            } catch (Exception unused) {
                bArr = new byte[0];
            }
            if (!Arrays.equals(bArr3, bArr)) {
                ko6Var.k = false;
                ko6Var.d(io6Var, "RETRY_CDN_HASH");
                return;
            }
            ko6Var.m(io6Var, bArr2);
        }
    }

    private final void b() {
        ko6 ko6Var = this.b;
        io6 io6Var = this.c;
        byte[] bArr = this.d;
        synchronized (ko6Var) {
            if (io6Var.e) {
                ko6Var.i(io6Var, bArr, false);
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
                ko6 ko6Var = this.b;
                io6 io6Var = this.c;
                byte[] bArr = this.d;
                synchronized (ko6Var) {
                    if (io6Var.e) {
                        ko6Var.i(io6Var, bArr, true);
                    }
                }
                return;
        }
    }
}
