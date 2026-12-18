package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class gd5 implements Runnable, r18 {
    public boolean a;
    public final v18 b;
    public final ps6 c;
    public final c d;

    public gd5(v18 v18Var, ps6 ps6Var, c cVar) {
        this.b = v18Var;
        this.c = ps6Var;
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
                    if (((od5) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.e4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        cm.r(this);
        this.b.n(this, v18.e4);
        this.c.run();
    }
}
