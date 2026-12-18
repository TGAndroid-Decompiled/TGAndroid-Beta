package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class udf {
    public static db6 a() {
        String a;
        cb6 cb6Var = (cb6) ts7.c().a(cb6.class);
        fwe fweVar = cb6Var.b;
        fweVar.getClass();
        tnf tnfVar = cb6Var.a;
        db6 db6Var = new db6(fweVar, tnfVar, (Executor) cb6Var.c.a.get());
        zjd zjdVar = new zjd((byte) 21, false);
        zjdVar.d = db6Var.f;
        r2e r2eVar = new r2e((byte) 13);
        r2eVar.c = db6.e();
        zjdVar.e = new ief(r2eVar);
        ty tyVar = new ty(zjdVar, 1);
        Task task = tnfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = re6.c.a(tnfVar.g);
        }
        mke.a(1, new if1(tnfVar, tyVar, k7f.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((fwe) db6Var.d.get()).b).incrementAndGet();
        return db6Var;
    }
}
