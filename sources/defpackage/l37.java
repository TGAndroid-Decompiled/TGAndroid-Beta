package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class l37 extends m37 {
    public final Object a = new Object();
    public Executor b;
    public zd3 c;
    public q27 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(q27 q27Var, ArrayList arrayList) {
        if (q27Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new j37(this, this.c, q27Var, arrayList, (byte) 1));
                } else {
                    this.d = q27Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        i3g.j("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
