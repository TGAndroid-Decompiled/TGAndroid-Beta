package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class a27 extends b27 {
    public final Object a = new Object();
    public Executor b;
    public t64 c;
    public f17 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(f17 f17Var, ArrayList arrayList) {
        if (f17Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new y17(this, this.c, f17Var, arrayList, (byte) 1));
                } else {
                    this.d = f17Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        oad.f("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
