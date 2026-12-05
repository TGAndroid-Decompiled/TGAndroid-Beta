package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class h07 extends i07 {
    public final Object a = new Object();
    public Executor b;
    public ap3 c;
    public mz6 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(mz6 mz6Var, ArrayList arrayList) {
        if (mz6Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new f07(this, this.c, mz6Var, arrayList, (byte) 1));
                } else {
                    this.d = mz6Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        b8d.i("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
