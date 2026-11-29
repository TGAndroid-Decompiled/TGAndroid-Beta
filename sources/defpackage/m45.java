package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class m45 implements Runnable, kp7 {
    public boolean a;
    public final op7 b;
    public final x56 c;
    public final c d;

    public m45(op7 op7Var, x56 x56Var, c cVar) {
        this.b = op7Var;
        this.c = x56Var;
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
                    if (((u45) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.d4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        hm.r(this);
        this.b.n(this, op7.d4);
        this.c.run();
    }
}
