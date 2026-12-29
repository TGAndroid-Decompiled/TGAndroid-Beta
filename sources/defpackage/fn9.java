package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class fn9 implements ax7 {
    public final int a;
    public final long b;
    public final y6b c;
    public final xm9 d;
    public ka5 e;
    public final bn9 f = new bn9(this, (byte) 6);
    public cn9 h;
    public boolean n;

    public fn9(int i, long j) {
        this.a = i;
        this.b = j;
        y6b y6bVar = new y6b(i, 0L, false);
        this.c = y6bVar;
        y6bVar.p = j;
        xm9 xm9Var = new xm9(i, j, new mc7(this, (byte) 29));
        xm9Var.z = true;
        this.d = xm9Var;
    }

    public final void a() {
        if (this.n) {
            return;
        }
        ex7.f(this.a).b(this, ex7.M3);
        this.c.a();
        this.d.r(false);
        if (mk7.w1(this.a).r4.D0.f) {
            ka5 D = c.F(this.a).D();
            this.e = D;
            bn9 bn9Var = this.f;
            ArrayList arrayList = D.d;
            if (!arrayList.contains(bn9Var)) {
                arrayList.add(bn9Var);
            }
            this.e.f();
        }
        this.n = true;
    }

    public final void b() {
        if (!this.n) {
            return;
        }
        ex7.f(this.a).n(this, ex7.M3);
        this.c.f();
        this.d.i();
        ka5 ka5Var = this.e;
        if (ka5Var != null) {
            ka5Var.d.remove(this.f);
            this.e = null;
        }
        this.n = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cn9 cn9Var;
        if (i == ex7.M3 && objArr[1] == this.c && (cn9Var = this.h) != null) {
            cn9Var.run();
        }
    }
}
