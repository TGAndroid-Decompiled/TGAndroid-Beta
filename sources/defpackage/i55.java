package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class i55 implements Runnable, gr7 {
    public boolean a;
    public final kr7 b;
    public final c96 c;
    public final c d;

    public i55(kr7 kr7Var, c96 c96Var, c cVar) {
        this.b = kr7Var;
        this.c = c96Var;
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
                    if (((q55) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.c4) {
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
        this.b.n(this, kr7.c4);
        this.c.run();
    }
}
