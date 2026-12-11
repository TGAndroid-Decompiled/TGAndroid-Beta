package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class d79 implements nu7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final t75 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public d79(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, t75 t75Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = t75Var;
        ru7.f(i).a(this, ru7.a2);
        gf4.H(i);
        if (!gf4.L(document, null, true, true).exists()) {
            gf4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            gf4.H(this.a);
            if (gf4.L(this.b, null, true, true).exists()) {
                this.f = true;
                ru7.f(this.a).n(this, ru7.a2);
                gf4.H(this.a);
                Utilities.e.b(new iz8(this, gf4.L(this.b, null, true, true), (byte) 10));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.a2) {
            a();
        }
    }
}
