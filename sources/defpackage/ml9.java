package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class ml9 implements uv7 {
    public final int a;
    public final long b;
    public final f5b c;
    public final dl9 d;
    public ja5 e;
    public final hl9 f = new hl9(this, (byte) 6);
    public il9 h;
    public boolean n;

    public ml9(int i, long j) {
        this.a = i;
        this.b = j;
        f5b f5bVar = new f5b(i, 0L, false);
        this.c = f5bVar;
        f5bVar.p = j;
        dl9 dl9Var = new dl9(i, j, new gb7(this, (byte) 29));
        dl9Var.y = true;
        this.d = dl9Var;
    }

    public final void a() {
        if (this.n) {
            return;
        }
        yv7.f(this.a).b(this, yv7.M3);
        this.c.a();
        this.d.q(false);
        if (gj7.w1(this.a).r4.C0.f) {
            ja5 D = c.F(this.a).D();
            this.e = D;
            hl9 hl9Var = this.f;
            ArrayList arrayList = D.d;
            if (!arrayList.contains(hl9Var)) {
                arrayList.add(hl9Var);
            }
            this.e.f();
        }
        this.n = true;
    }

    public final void b() {
        if (!this.n) {
            return;
        }
        yv7.f(this.a).n(this, yv7.M3);
        this.c.f();
        this.d.i();
        ja5 ja5Var = this.e;
        if (ja5Var != null) {
            ja5Var.d.remove(this.f);
            this.e = null;
        }
        this.n = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        il9 il9Var;
        if (i == yv7.M3 && objArr[1] == this.c && (il9Var = this.h) != null) {
            il9Var.run();
        }
    }
}
