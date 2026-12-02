package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class lye {
    public static f36 a() {
        String a;
        e36 e36Var = (e36) pk7.c().a(e36.class);
        mhe mheVar = e36Var.b;
        mheVar.getClass();
        c9f c9fVar = e36Var.a;
        f36 f36Var = new f36(mheVar, c9fVar, (Executor) e36Var.c.a.get());
        ?? obj = new Object();
        obj.c = f36Var.f;
        nyd nydVar = new nyd((byte) 7);
        nydVar.c = f36.e();
        obj.d = new pze(nydVar);
        dy dyVar = new dy((hea) obj, 1);
        Task task = c9fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = s66.c.a(c9fVar.g);
        }
        utb.c(1, new de1(c9fVar, dyVar, rse.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((mhe) f36Var.d.get()).b).incrementAndGet();
        return f36Var;
    }
}
