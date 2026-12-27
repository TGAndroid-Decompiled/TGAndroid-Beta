package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class su9 implements a38 {
    public final int a;
    public final long b;
    public final jgb c;
    public final ju9 d;
    public me5 e;
    public final nu9 f = new nu9(this, (byte) 6);
    public ou9 h;
    public boolean n;

    public su9(int i, long j) {
        this.a = i;
        this.b = j;
        jgb jgbVar = new jgb(i, 0L, false);
        this.c = jgbVar;
        jgbVar.p = j;
        ju9 ju9Var = new ju9(i, j, new gi7(this, (byte) 29));
        ju9Var.y = true;
        this.d = ju9Var;
    }

    public final void a() {
        if (this.n) {
            return;
        }
        e38.f(this.a).b(this, e38.M3);
        this.c.a();
        this.d.q(false);
        if (kq7.w1(this.a).r4.D0.f) {
            me5 D = c.F(this.a).D();
            this.e = D;
            nu9 nu9Var = this.f;
            ArrayList arrayList = D.d;
            if (!arrayList.contains(nu9Var)) {
                arrayList.add(nu9Var);
            }
            this.e.f();
        }
        this.n = true;
    }

    public final void b() {
        if (!this.n) {
            return;
        }
        e38.f(this.a).n(this, e38.M3);
        this.c.f();
        this.d.i();
        me5 me5Var = this.e;
        if (me5Var != null) {
            me5Var.d.remove(this.f);
            this.e = null;
        }
        this.n = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ou9 ou9Var;
        if (i == e38.M3 && objArr[1] == this.c && (ou9Var = this.h) != null) {
            ou9Var.run();
        }
    }
}
