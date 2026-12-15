package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class q85 implements Runnable, ov7 {
    public boolean a;
    public final sv7 b;
    public final oo6 c;
    public final c d;

    public q85(sv7 sv7Var, oo6 oo6Var, c cVar) {
        this.b = sv7Var;
        this.c = oo6Var;
        this.d = cVar;
    }

    public final void a() {
        if (!this.a) {
            c cVar = this.d;
            if (cVar.e != null) {
                ArrayList arrayList = cVar.K;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((y85) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.e4) {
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
        this.b.n(this, sv7.e4);
        this.c.run();
    }
}
