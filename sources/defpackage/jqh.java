package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class jqh {
    public static f66 a() {
        String a;
        e66 e66Var = (e66) ym7.c().a(e66.class);
        h8h h8hVar = e66Var.b;
        h8hVar.getClass();
        uzh uzhVar = e66Var.a;
        f66 f66Var = new f66(h8hVar, uzhVar, (Executor) e66Var.c.a.get());
        ewf ewfVar = new ewf((byte) 23, false);
        ewfVar.d = f66Var.f;
        y7g y7gVar = new y7g((byte) 18);
        y7gVar.c = f66.f();
        ewfVar.e = new iqh(y7gVar);
        cz czVar = new cz(ewfVar, 1);
        Task task = uzhVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = q96.c.a(uzhVar.g);
        }
        fhg.a(1, new te1(uzhVar, czVar, kjh.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((h8h) f66Var.d.get()).b).incrementAndGet();
        return f66Var;
    }
}
