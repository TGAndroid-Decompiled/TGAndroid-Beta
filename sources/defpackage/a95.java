package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class a95 implements Runnable, tw7 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final xw7 d;
    public final xo6 e;
    public final c f;
    public final int h;

    public a95(xw7 xw7Var, xo6 xo6Var, c cVar, int i) {
        this.d = xw7Var;
        this.e = xo6Var;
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
                    u95 e = u95.e(this.h);
                    mn4 mn4Var = new mn4(this, (byte) 28);
                    e.j(false);
                    if (e.e < 0) {
                        mn4Var.run();
                    } else {
                        e.q.add(mn4Var);
                    }
                }
                if (!this.a && this.c) {
                    ArrayList arrayList = cVar.K;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((i95) obj).d) {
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
        if (i == xw7.h4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        bm.r(this);
        this.d.n(this, xw7.h4);
        this.e.run();
    }
}
