package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class n79 implements zu7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final u75 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public n79(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, u75 u75Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = u75Var;
        dv7.f(i).a(this, dv7.a2);
        hf4.H(i);
        if (!hf4.L(document, null, true, true).exists()) {
            hf4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            hf4.H(this.a);
            if (hf4.L(this.b, null, true, true).exists()) {
                this.f = true;
                dv7.f(this.a).n(this, dv7.a2);
                hf4.H(this.a);
                Utilities.e.b(new rz8(this, hf4.L(this.b, null, true, true), (byte) 10));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.a2) {
            a();
        }
    }
}
