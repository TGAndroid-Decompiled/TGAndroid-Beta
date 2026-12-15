package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class h89 implements nv7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final l85 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public h89(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, l85 l85Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = l85Var;
        rv7.f(i).a(this, rv7.a2);
        wf4.H(i);
        if (!wf4.L(document, null, true, true).exists()) {
            wf4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            wf4.H(this.a);
            if (wf4.L(this.b, null, true, true).exists()) {
                this.f = true;
                rv7.f(this.a).n(this, rv7.a2);
                wf4.H(this.a);
                Utilities.e.b(new wz8(this, wf4.L(this.b, null, true, true), (byte) 11));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.a2) {
            a();
        }
    }
}
