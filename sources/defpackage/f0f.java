package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class f0f {
    public static u36 a() {
        String a;
        t36 t36Var = (t36) gl7.c().a(t36.class);
        gje gjeVar = t36Var.b;
        gjeVar.getClass();
        waf wafVar = t36Var.a;
        u36 u36Var = new u36(gjeVar, wafVar, (Executor) t36Var.c.a.get());
        ?? obj = new Object();
        obj.c = u36Var.f;
        g0e g0eVar = new g0e((byte) 7);
        g0eVar.c = u36.e();
        obj.d = new j1f(g0eVar);
        jy jyVar = new jy((zfa) obj, 1);
        Task task = wafVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = h76.c.a(wafVar.g);
        }
        pvb.c(1, new je1(wafVar, jyVar, lue.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((gje) u36Var.d.get()).b).incrementAndGet();
        return u36Var;
    }
}
