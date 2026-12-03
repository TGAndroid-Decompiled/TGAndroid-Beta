package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class m49 implements zr7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final t65 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public m49(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, t65 t65Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = t65Var;
        ds7.f(i).a(this, ds7.Y1);
        pe4.H(i);
        if (!pe4.L(document, null, true, true).exists()) {
            pe4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            pe4.H(this.a);
            if (pe4.L(this.b, null, true, true).exists()) {
                this.f = true;
                ds7.f(this.a).n(this, ds7.Y1);
                pe4.H(this.a);
                Utilities.e.c(new ms8(this, pe4.L(this.b, null, true, true), (byte) 27));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.Y1) {
            a();
        }
    }
}
