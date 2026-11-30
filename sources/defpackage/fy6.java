package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class fy6 extends gy6 {
    public final Object a = new Object();
    public Executor b;
    public zh4 c;
    public kx6 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(kx6 kx6Var, ArrayList arrayList) {
        if (kx6Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new dy6(this, this.c, kx6Var, arrayList, (byte) 1));
                } else {
                    this.d = kx6Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        p4d.j("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
