package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class s65 implements Runnable, ut7 {
    public boolean a;
    public final yt7 b;
    public final j86 c;
    public final c d;

    public s65(yt7 yt7Var, j86 j86Var, c cVar) {
        this.b = yt7Var;
        this.c = j86Var;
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
                    if (((a75) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.e4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        ul.r(this);
        this.b.n(this, yt7.e4);
        this.c.run();
    }
}
