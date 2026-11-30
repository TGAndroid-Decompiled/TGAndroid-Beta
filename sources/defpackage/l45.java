package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class l45 implements Runnable, hq7 {
    public boolean a;
    public final lq7 b;
    public final f66 c;
    public final c d;

    public l45(lq7 lq7Var, f66 f66Var, c cVar) {
        this.b = lq7Var;
        this.c = f66Var;
        this.d = cVar;
    }

    public final void a() {
        if (!this.a) {
            c cVar = this.d;
            if (cVar.e != null) {
                ArrayList arrayList = cVar.J;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((t45) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.c4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        hl.r(this);
        this.b.n(this, lq7.c4);
        this.c.run();
    }
}
