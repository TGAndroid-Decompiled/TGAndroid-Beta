package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class le5 implements Runnable, r28 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final v28 d;
    public final ht6 e;
    public final c f;
    public final int h;

    public le5(v28 v28Var, ht6 ht6Var, c cVar, int i) {
        this.d = v28Var;
        this.e = ht6Var;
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
                    hf5 e = hf5.e(this.h);
                    w85 w85Var = new w85(this, (byte) 6);
                    e.j(false);
                    if (e.e < 0) {
                        w85Var.run();
                    } else {
                        e.q.add(w85Var);
                    }
                }
                if (!this.a && this.c) {
                    ArrayList arrayList = cVar.K;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((te5) obj).d) {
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
        if (i == v28.i4) {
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
        this.d.n(this, v28.i4);
        this.e.run();
    }
}
