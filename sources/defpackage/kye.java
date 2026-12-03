package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class kye {
    public static g36 a() {
        String a;
        f36 f36Var = (f36) pk7.c().a(f36.class);
        lhe lheVar = f36Var.b;
        lheVar.getClass();
        b9f b9fVar = f36Var.a;
        g36 g36Var = new g36(lheVar, b9fVar, (Executor) f36Var.c.a.get());
        ?? obj = new Object();
        obj.c = g36Var.f;
        myd mydVar = new myd((byte) 7);
        mydVar.c = g36.e();
        obj.d = new oze(mydVar);
        ey eyVar = new ey((hea) obj, 1);
        Task task = b9fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = t66.c.a(b9fVar.g);
        }
        zzb.c(1, new ee1(b9fVar, eyVar, qse.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((lhe) g36Var.d.get()).b).incrementAndGet();
        return g36Var;
    }
}
