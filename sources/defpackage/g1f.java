package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class g1f {
    public static a56 a() {
        String a;
        z46 z46Var = (z46) mm7.c().a(z46.class);
        zje zjeVar = z46Var.b;
        zjeVar.getClass();
        pbf pbfVar = z46Var.a;
        a56 a56Var = new a56(zjeVar, pbfVar, (Executor) z46Var.c.a.get());
        ?? obj = new Object();
        obj.c = a56Var.f;
        z0e z0eVar = new z0e((byte) 7);
        z0eVar.c = a56.e();
        obj.d = new d2f(z0eVar);
        oy oyVar = new oy((t7d) obj, 1);
        Task task = pbfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = o86.c.a(pbfVar.g);
        }
        kwb.c(1, new oe1(pbfVar, oyVar, eve.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((zje) a56Var.d.get()).b).incrementAndGet();
        return a56Var;
    }
}
