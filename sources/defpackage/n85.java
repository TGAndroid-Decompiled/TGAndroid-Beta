package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class n85 implements Runnable, kv7 {
    public boolean a;
    public final ov7 b;
    public final lo6 c;
    public final c d;

    public n85(ov7 ov7Var, lo6 lo6Var, c cVar) {
        this.b = ov7Var;
        this.c = lo6Var;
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
                    if (((v85) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.e4) {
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
        this.b.n(this, ov7.e4);
        this.c.run();
    }
}
