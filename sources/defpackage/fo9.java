package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class fo9 implements tw7 {
    public final int a;
    public final long b;
    public final r8b c;
    public final wn9 d;
    public e95 e;
    public final ao9 f = new ao9(this, (byte) 6);
    public bo9 h;
    public boolean n;

    public fo9(int i, long j) {
        this.a = i;
        this.b = j;
        r8b r8bVar = new r8b(i, 0L, false);
        this.c = r8bVar;
        r8bVar.p = j;
        wn9 wn9Var = new wn9(i, j, new qc7(this, (byte) 29));
        wn9Var.y = true;
        this.d = wn9Var;
    }

    public final void a() {
        if (this.n) {
            return;
        }
        xw7.f(this.a).b(this, xw7.M3);
        this.c.a();
        this.d.q(false);
        if (pk7.u1(this.a).n4.B0.f) {
            e95 D = c.F(this.a).D();
            this.e = D;
            ao9 ao9Var = this.f;
            ArrayList arrayList = D.d;
            if (!arrayList.contains(ao9Var)) {
                arrayList.add(ao9Var);
            }
            this.e.f();
        }
        this.n = true;
    }

    public final void b() {
        if (!this.n) {
            return;
        }
        xw7.f(this.a).n(this, xw7.M3);
        this.c.f();
        this.d.i();
        e95 e95Var = this.e;
        if (e95Var != null) {
            e95Var.d.remove(this.f);
            this.e = null;
        }
        this.n = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bo9 bo9Var;
        if (i == xw7.M3 && objArr[1] == this.c && (bo9Var = this.h) != null) {
            bo9Var.run();
        }
    }
}
