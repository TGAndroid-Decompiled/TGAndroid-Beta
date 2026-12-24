package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class pe5 implements Runnable, f38 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final j38 d;
    public final kt6 e;
    public final c f;
    public final int h;

    public pe5(j38 j38Var, kt6 kt6Var, c cVar, int i) {
        this.d = j38Var;
        this.e = kt6Var;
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
                    lf5 e = lf5.e(this.h);
                    rb5 rb5Var = new rb5(this, (byte) 4);
                    e.j(false);
                    if (e.e < 0) {
                        rb5Var.run();
                    } else {
                        e.q.add(rb5Var);
                    }
                }
                if (!this.a && this.c) {
                    ArrayList arrayList = cVar.K;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((xe5) obj).d) {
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
        if (i == j38.i4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        cn.r(this);
        this.d.n(this, j38.i4);
        this.e.run();
    }
}
