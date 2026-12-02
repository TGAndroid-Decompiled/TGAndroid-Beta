package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class n49 implements as7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final u65 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public n49(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, u65 u65Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = u65Var;
        es7.f(i).a(this, es7.Y1);
        qe4.H(i);
        if (!qe4.L(document, null, true, true).exists()) {
            qe4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            qe4.H(this.a);
            if (qe4.L(this.b, null, true, true).exists()) {
                this.f = true;
                es7.f(this.a).n(this, es7.Y1);
                qe4.H(this.a);
                Utilities.e.c(new ns8(this, qe4.L(this.b, null, true, true), (byte) 27));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.Y1) {
            a();
        }
    }
}
