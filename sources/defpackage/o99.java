package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class o99 implements ax7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final ca5 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public o99(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, ca5 ca5Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = ca5Var;
        ex7.f(i).a(this, ex7.a2);
        pg4.I(i);
        if (!pg4.M(document, null, true, true).exists()) {
            pg4.I(i).a0(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            pg4.I(this.a);
            if (pg4.M(this.b, null, true, true).exists()) {
                this.f = true;
                ex7.f(this.a).n(this, ex7.a2);
                pg4.I(this.a);
                Utilities.e.b(new n99(this, pg4.M(this.b, null, true, true), (byte) 0));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.a2) {
            a();
        }
    }
}
