package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class f49 implements ss7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final i75 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public f49(int i, TLRPC.Document document, nxc nxcVar, int i2, i75 i75Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = i75Var;
        ws7.f(i).a(this, ws7.a2);
        le4.I(i);
        if (!le4.M(document, null, true, true).exists()) {
            le4.I(i).a0(document, nxcVar, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            le4.I(this.a);
            if (le4.M(this.b, null, true, true).exists()) {
                this.f = true;
                ws7.f(this.a).n(this, ws7.a2);
                le4.I(this.a);
                Utilities.e.b(new e49(this, le4.M(this.b, null, true, true), (byte) 0));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.a2) {
            a();
        }
    }
}
