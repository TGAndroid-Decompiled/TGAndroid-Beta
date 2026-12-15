package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class d27 extends e27 {
    public final Object a = new Object();
    public Executor b;
    public v64 c;
    public i17 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(i17 i17Var, ArrayList arrayList) {
        if (i17Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new b27(this, this.c, i17Var, arrayList, (byte) 1));
                } else {
                    this.d = i17Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        xad.f("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
