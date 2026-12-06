package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class n07 extends o07 {
    public final Object a = new Object();
    public Executor b;
    public pm4 c;
    public sz6 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(sz6 sz6Var, ArrayList arrayList) {
        if (sz6Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new l07(this, this.c, sz6Var, arrayList, (byte) 1));
                } else {
                    this.d = sz6Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        i8d.i("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
