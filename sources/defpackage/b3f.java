package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class b3f {
    public static v56 a() {
        String a;
        u56 u56Var = (u56) zm7.c().a(u56.class);
        vle vleVar = u56Var.b;
        vleVar.getClass();
        jdf jdfVar = u56Var.a;
        v56 v56Var = new v56(vleVar, jdfVar, (Executor) u56Var.c.a.get());
        ?? obj = new Object();
        obj.c = v56Var.f;
        zxd zxdVar = new zxd((byte) 9);
        zxdVar.c = v56.e();
        obj.d = new x3f(zxdVar);
        oy oyVar = new oy((o9d) obj, 1);
        Task task = jdfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = k96.c.a(jdfVar.g);
        }
        j4c.c(1, new re1(jdfVar, oyVar, zwe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((vle) v56Var.d.get()).b).incrementAndGet();
        return v56Var;
    }
}
