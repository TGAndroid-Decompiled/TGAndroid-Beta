package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class dx6 extends ex6 {
    public final Object a = new Object();
    public Executor b;
    public e44 c;
    public iw6 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(iw6 iw6Var, ArrayList arrayList) {
        if (iw6Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new bx6(this, this.c, iw6Var, arrayList, (byte) 1));
                } else {
                    this.d = iw6Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        m6d.h("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
