package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class g6f {
    public static k66 a() {
        String a;
        j66 j66Var = (j66) eo7.c().a(j66.class);
        hpe hpeVar = j66Var.b;
        hpeVar.getClass();
        wgf wgfVar = j66Var.a;
        k66 k66Var = new k66(hpeVar, wgfVar, (Executor) j66Var.c.a.get());
        ?? obj = new Object();
        obj.c = k66Var.f;
        b0e b0eVar = new b0e((byte) 10);
        b0eVar.c = k66.f();
        obj.d = new k7f(b0eVar);
        oy oyVar = new oy((xcd) obj, 1);
        Task task = wgfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = z96.c.a(wgfVar.g);
        }
        m0c.c(1, new ne1(wgfVar, oyVar, l0f.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((hpe) k66Var.d.get()).b).incrementAndGet();
        return k66Var;
    }
}
