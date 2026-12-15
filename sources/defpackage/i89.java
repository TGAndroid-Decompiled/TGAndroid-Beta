package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class i89 implements ov7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final m85 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public i89(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, m85 m85Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = m85Var;
        sv7.f(i).a(this, sv7.a2);
        xf4.H(i);
        if (!xf4.L(document, null, true, true).exists()) {
            xf4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            xf4.H(this.a);
            if (xf4.L(this.b, null, true, true).exists()) {
                this.f = true;
                sv7.f(this.a).n(this, sv7.a2);
                xf4.H(this.a);
                Utilities.e.b(new xz8(this, xf4.L(this.b, null, true, true), (byte) 11));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.a2) {
            a();
        }
    }
}
