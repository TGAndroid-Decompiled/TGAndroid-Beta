package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class mn3 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final Object f;
    public final Object h;

    public mn3(zp3 zp3Var, int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        this.f = zp3Var;
        this.e = i;
        this.b = j;
        this.h = chat;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ((zp3) this.f).R4(this.e, this.b, (TLRPC.Chat) this.h, this.c, this.d);
                return;
            default:
                c4b c4bVar = (c4b) this.f;
                long j = this.b;
                boolean z = this.c;
                boolean z2 = this.d;
                String str = (String) this.h;
                int i = this.e;
                synchronized (c4bVar) {
                    if (j > c4bVar.e) {
                        c4bVar.e = j;
                        c4bVar.z().edit().putLong("simb_seq", c4bVar.e).commit();
                    }
                }
                c4bVar.R.i = c4bVar.j("login");
                if (z) {
                    if (z2 || c4bVar.q(c4bVar.a())) {
                        if (!TextUtils.equals(str, c4bVar.a())) {
                            i = -1;
                        }
                        c4bVar.Q = i;
                        c4bVar.M = z2;
                        c4bVar.u(null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public mn3(c4b c4bVar, long j, boolean z, boolean z2, String str, int i) {
        this.f = c4bVar;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.h = str;
        this.e = i;
    }
}
