package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class f3f {
    public static y56 a() {
        String a;
        x56 x56Var = (x56) cn7.c().a(x56.class);
        zle zleVar = x56Var.b;
        zleVar.getClass();
        ndf ndfVar = x56Var.a;
        y56 y56Var = new y56(zleVar, ndfVar, (Executor) x56Var.c.a.get());
        ?? obj = new Object();
        obj.c = y56Var.f;
        dyd dydVar = new dyd((byte) 9);
        dydVar.c = y56.e();
        obj.d = new b4f(dydVar);
        oy oyVar = new oy((s9d) obj, 1);
        Task task = ndfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = n96.c.a(ndfVar.g);
        }
        n4c.c(1, new re1(ndfVar, oyVar, dxe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((zle) y56Var.d.get()).b).incrementAndGet();
        return y56Var;
    }
}
