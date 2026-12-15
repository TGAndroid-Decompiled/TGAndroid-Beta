package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class g27 extends h27 {
    public final Object a = new Object();
    public Executor b;
    public w64 c;
    public l17 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(l17 l17Var, ArrayList arrayList) {
        if (l17Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new e27(this, this.c, l17Var, arrayList, (byte) 1));
                } else {
                    this.d = l17Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        bbd.f("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
