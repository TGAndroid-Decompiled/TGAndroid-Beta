package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class e89 implements kv7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final j85 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public e89(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, j85 j85Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = j85Var;
        ov7.f(i).a(this, ov7.a2);
        uf4.H(i);
        if (!uf4.L(document, null, true, true).exists()) {
            uf4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            uf4.H(this.a);
            if (uf4.L(this.b, null, true, true).exists()) {
                this.f = true;
                ov7.f(this.a).n(this, ov7.a2);
                uf4.H(this.a);
                Utilities.e.b(new j09(this, uf4.L(this.b, null, true, true), (byte) 10));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.a2) {
            a();
        }
    }
}
