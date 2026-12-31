package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class oz6 extends pz6 {
    public final Object a = new Object();
    public Executor b;
    public b93 c;
    public ty6 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(ty6 ty6Var, ArrayList arrayList) {
        if (ty6Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new mz6(this, this.c, ty6Var, arrayList, (byte) 1));
                } else {
                    this.d = ty6Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        scg.i("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
