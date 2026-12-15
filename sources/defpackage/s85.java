package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class s85 implements Runnable, qv7 {
    public boolean a;
    public final uv7 b;
    public final qo6 c;
    public final c d;

    public s85(uv7 uv7Var, qo6 qo6Var, c cVar) {
        this.b = uv7Var;
        this.c = qo6Var;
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
                    if (((a95) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.e4) {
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
        this.b.n(this, uv7.e4);
        this.c.run();
    }
}
