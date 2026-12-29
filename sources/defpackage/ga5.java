package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class ga5 implements Runnable, ax7 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final ex7 d;
    public final dn6 e;
    public final c f;
    public final int h;

    public ga5(ex7 ex7Var, dn6 dn6Var, c cVar, int i) {
        this.d = ex7Var;
        this.e = dn6Var;
        this.f = cVar;
        this.h = i;
    }

    public final void a() {
        if (!this.a) {
            c cVar = this.f;
            if (cVar.e != null) {
                int i = 0;
                if (!this.b) {
                    this.b = true;
                    bb5 e = bb5.e(this.h);
                    s45 s45Var = new s45(this, (byte) 6);
                    e.k(false);
                    if (e.e < 0) {
                        s45Var.run();
                    } else {
                        e.v.add(s45Var);
                    }
                }
                if (!this.a && this.c) {
                    ArrayList arrayList = cVar.K;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((oa5) obj).d) {
                            return;
                        }
                    }
                    run();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.i4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        nm.r(this);
        this.d.n(this, ex7.i4);
        this.e.run();
    }
}
