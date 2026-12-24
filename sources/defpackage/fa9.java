package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class fa9 implements tw7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final w85 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public fa9(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, w85 w85Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = w85Var;
        xw7.f(i).a(this, xw7.a2);
        uf4.I(i);
        if (!uf4.M(document, null, true, true).exists()) {
            uf4.I(i).a0(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            uf4.I(this.a);
            if (uf4.M(this.b, null, true, true).exists()) {
                this.f = true;
                xw7.f(this.a).n(this, xw7.a2);
                uf4.I(this.a);
                Utilities.e.b(new d09(this, uf4.M(this.b, null, true, true), (byte) 16));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.a2) {
            a();
        }
    }
}
