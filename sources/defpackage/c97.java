package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class c97 extends d97 {
    public final Object a = new Object();
    public Executor b;
    public bl3 c;
    public h87 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(h87 h87Var, ArrayList arrayList) {
        if (h87Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new a97(this, this.c, h87Var, arrayList, (byte) 1));
                } else {
                    this.d = h87Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        yaf.i("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
