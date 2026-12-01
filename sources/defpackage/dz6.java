package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class dz6 extends ez6 {
    public final Object a = new Object();
    public Executor b;
    public fo3 c;
    public iy6 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(iy6 iy6Var, ArrayList arrayList) {
        if (iy6Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new bz6(this, this.c, iy6Var, arrayList, (byte) 1));
                } else {
                    this.d = iy6Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        s5d.j("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
