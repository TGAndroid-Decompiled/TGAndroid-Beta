package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class p85 implements Runnable, nv7 {
    public boolean a;
    public final rv7 b;
    public final no6 c;
    public final c d;

    public p85(rv7 rv7Var, no6 no6Var, c cVar) {
        this.b = rv7Var;
        this.c = no6Var;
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
                    if (((x85) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.e4) {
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
        this.b.n(this, rv7.e4);
        this.c.run();
    }
}
