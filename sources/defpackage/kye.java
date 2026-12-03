package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class kye {
    public static e36 a() {
        String a;
        d36 d36Var = (d36) ok7.c().a(d36.class);
        lhe lheVar = d36Var.b;
        lheVar.getClass();
        b9f b9fVar = d36Var.a;
        e36 e36Var = new e36(lheVar, b9fVar, (Executor) d36Var.c.a.get());
        ?? obj = new Object();
        obj.c = e36Var.f;
        myd mydVar = new myd((byte) 7);
        mydVar.c = e36.e();
        obj.d = new oze(mydVar);
        dy dyVar = new dy((gea) obj, 1);
        Task task = b9fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = r66.c.a(b9fVar.g);
        }
        ttb.c(1, new de1(b9fVar, dyVar, qse.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((lhe) e36Var.d.get()).b).incrementAndGet();
        return e36Var;
    }
}
