package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class sh9 implements ss7 {
    public final int a;
    public final long b;
    public final c0b c;
    public final kh9 d;
    public q75 e;
    public final oh9 f = new oh9(this, (byte) 6);
    public ph9 h;
    public boolean n;

    public sh9(int i, long j) {
        this.a = i;
        this.b = j;
        c0b c0bVar = new c0b(i, 0L, false);
        this.c = c0bVar;
        c0bVar.p = j;
        kh9 kh9Var = new kh9(i, j, new i87(this, (byte) 29));
        kh9Var.z = true;
        this.d = kh9Var;
    }

    public final void a() {
        if (this.n) {
            return;
        }
        ws7.f(this.a).b(this, ws7.M3);
        this.c.a();
        this.d.r(false);
        if (gg7.w1(this.a).r4.D0.f) {
            q75 D = c.F(this.a).D();
            this.e = D;
            oh9 oh9Var = this.f;
            ArrayList arrayList = D.d;
            if (!arrayList.contains(oh9Var)) {
                arrayList.add(oh9Var);
            }
            this.e.f();
        }
        this.n = true;
    }

    public final void b() {
        if (!this.n) {
            return;
        }
        ws7.f(this.a).n(this, ws7.M3);
        this.c.f();
        this.d.i();
        q75 q75Var = this.e;
        if (q75Var != null) {
            q75Var.d.remove(this.f);
            this.e = null;
        }
        this.n = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ph9 ph9Var;
        if (i == ws7.M3 && objArr[1] == this.c && (ph9Var = this.h) != null) {
            ph9Var.run();
        }
    }
}
