package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class j37 extends k37 {
    public final Object a = new Object();
    public Executor b;
    public zd3 c;
    public o27 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(o27 o27Var, ArrayList arrayList) {
        if (o27Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new h37(this, this.c, o27Var, arrayList, (byte) 1));
                } else {
                    this.d = o27Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        hed.f("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
