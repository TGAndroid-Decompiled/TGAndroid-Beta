package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class m75 implements Runnable, ss7 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final ws7 d;
    public final mj6 e;
    public final c f;
    public final int h;

    public m75(ws7 ws7Var, mj6 mj6Var, c cVar, int i) {
        this.d = ws7Var;
        this.e = mj6Var;
        this.f = cVar;
        this.h = i;
    }

    public final void a() {
        if (!this.a) {
            c cVar = this.f;
            if (cVar.e != null) {
                int i = 0;
                if (!this.b) {
                    this.b = true;
                    h85 e = h85.e(this.h);
                    u65 u65Var = new u65(this, (byte) 3);
                    e.k(false);
                    if (e.e < 0) {
                        u65Var.run();
                    } else {
                        e.v.add(u65Var);
                    }
                }
                if (!this.a && this.c) {
                    ArrayList arrayList = cVar.K;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((u75) obj).d) {
                            return;
                        }
                    }
                    run();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.i4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        pm.r(this);
        this.d.n(this, ws7.i4);
        this.e.run();
    }
}
