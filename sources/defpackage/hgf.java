package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class hgf {
    public static lc6 a() {
        String a;
        kc6 kc6Var = (kc6) fu7.c().a(kc6.class);
        tye tyeVar = kc6Var.b;
        tyeVar.getClass();
        gqf gqfVar = kc6Var.a;
        lc6 lc6Var = new lc6(tyeVar, gqfVar, (Executor) kc6Var.c.a.get());
        omd omdVar = new omd((byte) 21, false);
        omdVar.d = lc6Var.f;
        g5e g5eVar = new g5e((byte) 13);
        g5eVar.c = lc6.f();
        omdVar.e = new vgf(g5eVar);
        tz tzVar = new tz(omdVar, 1);
        Task task = gqfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = ag6.c.a(gqfVar.g);
        }
        ide.a(1, new ig1(gqfVar, tzVar, x9f.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((tye) lc6Var.d.get()).b).incrementAndGet();
        return lc6Var;
    }
}
