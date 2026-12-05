package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class b0f {
    public static p36 a() {
        String a;
        o36 o36Var = (o36) al7.c().a(o36.class);
        bje bjeVar = o36Var.b;
        bjeVar.getClass();
        qaf qafVar = o36Var.a;
        p36 p36Var = new p36(bjeVar, qafVar, (Executor) o36Var.c.a.get());
        ?? obj = new Object();
        obj.c = p36Var.f;
        c0e c0eVar = new c0e((byte) 7);
        c0eVar.c = p36.e();
        obj.d = new f1f(c0eVar);
        ey eyVar = new ey((ofa) obj, 1);
        Task task = qafVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = c76.c.a(qafVar.g);
        }
        wub.c(1, new ee1(qafVar, eyVar, gue.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((bje) p36Var.d.get()).b).incrementAndGet();
        return p36Var;
    }
}
