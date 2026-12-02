package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class d65 implements Runnable, as7 {
    public boolean a;
    public final es7 b;
    public final x96 c;
    public final c d;

    public d65(es7 es7Var, x96 x96Var, c cVar) {
        this.b = es7Var;
        this.c = x96Var;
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
                    if (((l65) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.c4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        ol.r(this);
        this.b.n(this, es7.c4);
        this.c.run();
    }
}
