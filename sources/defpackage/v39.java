package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class v39 implements jr7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final a65 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public v39(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, a65 a65Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = a65Var;
        nr7.f(i).a(this, nr7.Y1);
        vd4.H(i);
        if (!vd4.L(document, null, true, true).exists()) {
            vd4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            vd4.H(this.a);
            if (vd4.L(this.b, null, true, true).exists()) {
                this.f = true;
                nr7.f(this.a).n(this, nr7.Y1);
                vd4.H(this.a);
                Utilities.e.c(new is8(this, vd4.L(this.b, null, true, true), (byte) 26));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.Y1) {
            a();
        }
    }
}
