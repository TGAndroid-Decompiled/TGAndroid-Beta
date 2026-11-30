package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class q35 implements Runnable, ap7 {
    public boolean a;
    public final ep7 b;
    public final c76 c;
    public final c d;

    public q35(ep7 ep7Var, c76 c76Var, c cVar) {
        this.b = ep7Var;
        this.c = c76Var;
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
                    if (((y35) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.d4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        gl.r(this);
        this.b.n(this, ep7.d4);
        this.c.run();
    }
}
