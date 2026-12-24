package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ak3 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final Object f;
    public final Object h;

    public ak3(om3 om3Var, int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        this.f = om3Var;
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
                ((om3) this.f).K4(this.e, this.b, (TLRPC.Chat) this.h, this.c, this.d);
                return;
            default:
                swa swaVar = (swa) this.f;
                long j = this.b;
                boolean z = this.c;
                boolean z2 = this.d;
                String str = (String) this.h;
                int i = this.e;
                synchronized (swaVar) {
                    if (j > swaVar.e) {
                        swaVar.e = j;
                        swaVar.z().edit().putLong("simb_seq", swaVar.e).commit();
                    }
                }
                swaVar.O.i = swaVar.j("login");
                if (z) {
                    if (z2 || swaVar.q(swaVar.a())) {
                        if (!TextUtils.equals(str, swaVar.a())) {
                            i = -1;
                        }
                        swaVar.N = i;
                        swaVar.J = z2;
                        swaVar.u(null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ak3(swa swaVar, long j, boolean z, boolean z2, String str, int i) {
        this.f = swaVar;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.h = str;
        this.e = i;
    }
}
