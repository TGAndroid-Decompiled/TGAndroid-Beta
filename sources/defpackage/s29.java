package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class s29 implements hq7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final c55 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public s29(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, c55 c55Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = c55Var;
        lq7.f(i).a(this, lq7.Y1);
        zc4.H(i);
        if (!zc4.K(document, null, true, true).exists()) {
            zc4.H(i).Y(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            zc4.H(this.a);
            if (zc4.K(this.b, null, true, true).exists()) {
                this.f = true;
                lq7.f(this.a).n(this, lq7.Y1);
                zc4.H(this.a);
                Utilities.e.c(new er8(this, zc4.K(this.b, null, true, true), (byte) 26));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.Y1) {
            a();
        }
    }
}
