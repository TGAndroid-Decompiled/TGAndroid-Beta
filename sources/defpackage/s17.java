package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class s17 extends t17 {
    public final Object a = new Object();
    public Executor b;
    public cv4 c;
    public x07 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(x07 x07Var, ArrayList arrayList) {
        if (x07Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new q17(this, this.c, x07Var, arrayList, (byte) 1));
                } else {
                    this.d = x07Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        c9d.i("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
