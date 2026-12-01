package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
public abstract class jxe {
    public static k26 a() {
        String a;
        j26 j26Var = (j26) uj7.c().a(j26.class);
        kge kgeVar = j26Var.b;
        kgeVar.getClass();
        y7f y7fVar = j26Var.a;
        k26 k26Var = new k26(kgeVar, y7fVar, (Executor) j26Var.c.a.get());
        ?? obj = new Object();
        obj.c = k26Var.f;
        jxd jxdVar = new jxd((byte) 7);
        jxdVar.c = k26.e();
        obj.d = new nye(jxdVar);
        px pxVar = new px((oda) obj, 1);
        Task task = y7fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = x56.c.a(y7fVar.g);
        }
        ksb.c(1, new rd1(y7fVar, pxVar, ore.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((kge) k26Var.d.get()).b.incrementAndGet();
        return k26Var;
    }
}
