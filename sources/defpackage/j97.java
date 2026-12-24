package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class j97 extends k97 {
    public final Object a = new Object();
    public Executor b;
    public ei3 c;
    public o87 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(o87 o87Var, ArrayList arrayList) {
        if (o87Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new h97(this, this.c, o87Var, arrayList, (byte) 1));
                } else {
                    this.d = o87Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        uod.j("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
