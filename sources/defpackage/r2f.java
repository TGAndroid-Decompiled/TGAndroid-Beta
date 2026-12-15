package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class r2f {
    public static t56 a() {
        String a;
        s56 s56Var = (s56) wm7.c().a(s56.class);
        lle lleVar = s56Var.b;
        lleVar.getClass();
        zcf zcfVar = s56Var.a;
        t56 t56Var = new t56(lleVar, zcfVar, (Executor) s56Var.c.a.get());
        ?? obj = new Object();
        obj.c = t56Var.f;
        pxd pxdVar = new pxd((byte) 9);
        pxdVar.c = t56.e();
        obj.d = new n3f(pxdVar);
        oy oyVar = new oy((f9d) obj, 1);
        Task task = zcfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = i96.c.a(zcfVar.g);
        }
        c4c.c(1, new re1(zcfVar, oyVar, pwe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((lle) t56Var.d.get()).b).incrementAndGet();
        return t56Var;
    }
}
