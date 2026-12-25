package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class u87 extends v87 {
    public final Object a = new Object();
    public Executor b;
    public ci3 c;
    public z77 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(z77 z77Var, ArrayList arrayList) {
        if (z77Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new s87(this, this.c, z77Var, arrayList, (byte) 1));
                } else {
                    this.d = z77Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        pod.j("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
