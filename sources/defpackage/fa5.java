package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class fa5 implements Runnable, uv7 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final yv7 d;
    public final vm6 e;
    public final c f;
    public final int h;

    public fa5(yv7 yv7Var, vm6 vm6Var, c cVar, int i) {
        this.d = yv7Var;
        this.e = vm6Var;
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
                    za5 e = za5.e(this.h);
                    r45 r45Var = new r45(this, (byte) 6);
                    e.k(false);
                    if (e.e < 0) {
                        r45Var.run();
                    } else {
                        e.v.add(r45Var);
                    }
                }
                if (!this.a && this.c) {
                    ArrayList arrayList = cVar.K;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((na5) obj).d) {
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
        if (i == yv7.i4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        nm.r(this);
        this.d.n(this, yv7.i4);
        this.e.run();
    }
}
