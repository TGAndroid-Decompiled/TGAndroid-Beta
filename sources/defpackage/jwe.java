package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
public abstract class jwe {
    public static n16 a() {
        String a;
        m16 m16Var = (m16) ui7.c().a(m16.class);
        kfe kfeVar = m16Var.b;
        kfeVar.getClass();
        z6f z6fVar = m16Var.a;
        n16 n16Var = new n16(kfeVar, z6fVar, (Executor) m16Var.c.a.get());
        ?? obj = new Object();
        obj.c = n16Var.f;
        jwd jwdVar = new jwd((byte) 7);
        jwdVar.c = n16.e();
        obj.d = new oxe(jwdVar);
        qx qxVar = new qx((nca) obj, 1);
        Task task = z6fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = a56.c.a(z6fVar.g);
        }
        irb.c(1, new fd1(z6fVar, qxVar, pqe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 2));
        ((kfe) n16Var.d.get()).b.incrementAndGet();
        return n16Var;
    }
}
