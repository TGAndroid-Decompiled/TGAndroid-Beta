package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class g17 extends h17 {
    public final Object a = new Object();
    public Executor b;
    public av4 c;
    public l07 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(l07 l07Var, ArrayList arrayList) {
        if (l07Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new e17(this, this.c, l07Var, arrayList, (byte) 1));
                } else {
                    this.d = l07Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        t8d.i("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
