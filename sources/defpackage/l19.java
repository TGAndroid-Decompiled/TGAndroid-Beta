package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class l19 implements ap7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final s45 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public l19(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, s45 s45Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = s45Var;
        ep7.f(i).a(this, ep7.Y1);
        tc4.H(i);
        if (!tc4.K(document, null, true, true).exists()) {
            tc4.H(i).Y(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            tc4.H(this.a);
            if (tc4.K(this.b, null, true, true).exists()) {
                this.f = true;
                ep7.f(this.a).n(this, ep7.Y1);
                tc4.H(this.a);
                Utilities.e.c(new wp8(this, tc4.K(this.b, null, true, true), (byte) 25));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.Y1) {
            a();
        }
    }
}
