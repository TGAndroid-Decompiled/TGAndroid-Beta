package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class cz6 extends dz6 {
    public final Object a = new Object();
    public Executor b;
    public eo3 c;
    public hy6 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(hy6 hy6Var, ArrayList arrayList) {
        if (hy6Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new az6(this, this.c, hy6Var, arrayList, (byte) 1));
                } else {
                    this.d = hy6Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        p5d.j("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
