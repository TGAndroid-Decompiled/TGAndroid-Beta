package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class d3f {
    public static w56 a() {
        String a;
        v56 v56Var = (v56) an7.c().a(v56.class);
        xle xleVar = v56Var.b;
        xleVar.getClass();
        ldf ldfVar = v56Var.a;
        w56 w56Var = new w56(xleVar, ldfVar, (Executor) v56Var.c.a.get());
        ?? obj = new Object();
        obj.c = w56Var.f;
        byd bydVar = new byd((byte) 9);
        bydVar.c = w56.e();
        obj.d = new z3f(bydVar);
        oy oyVar = new oy((q9d) obj, 1);
        Task task = ldfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = l96.c.a(ldfVar.g);
        }
        l4c.c(1, new re1(ldfVar, oyVar, bxe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((xle) w56Var.d.get()).b).incrementAndGet();
        return w56Var;
    }
}
