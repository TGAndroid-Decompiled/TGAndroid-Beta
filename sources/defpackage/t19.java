package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class t19 implements kp7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final i45 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public t19(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, i45 i45Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = i45Var;
        op7.f(i).a(this, op7.Y1);
        ad4.G(i);
        if (!ad4.J(document, null, true, true).exists()) {
            ad4.G(i).X(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            ad4.G(this.a);
            if (ad4.J(this.b, null, true, true).exists()) {
                this.f = true;
                op7.f(this.a).n(this, op7.Y1);
                ad4.G(this.a);
                Utilities.e.c(new lr8(this, ad4.J(this.b, null, true, true), (byte) 23));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.Y1) {
            a();
        }
    }
}
