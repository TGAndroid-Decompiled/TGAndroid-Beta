package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class j55 implements Runnable, jr7 {
    public boolean a;
    public final nr7 b;
    public final d96 c;
    public final c d;

    public j55(nr7 nr7Var, d96 d96Var, c cVar) {
        this.b = nr7Var;
        this.c = d96Var;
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
                    if (((r55) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.c4) {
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
        this.b.n(this, nr7.c4);
        this.c.run();
    }
}
