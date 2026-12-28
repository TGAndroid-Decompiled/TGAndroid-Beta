package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class e27 extends f27 {
    public final Object a = new Object();
    public Executor b;
    public yd3 c;
    public j17 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(j17 j17Var, ArrayList arrayList) {
        if (j17Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new c27(this, this.c, j17Var, arrayList, (byte) 1));
                } else {
                    this.d = j17Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        i1g.h("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
