package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
public abstract class nxe {
    public static k26 a() {
        String a;
        j26 j26Var = (j26) vj7.c().a(j26.class);
        oge ogeVar = j26Var.b;
        ogeVar.getClass();
        c8f c8fVar = j26Var.a;
        k26 k26Var = new k26(ogeVar, c8fVar, (Executor) j26Var.c.a.get());
        ?? obj = new Object();
        obj.c = k26Var.f;
        nxd nxdVar = new nxd((byte) 7);
        nxdVar.c = k26.e();
        obj.d = new rye(nxdVar);
        px pxVar = new px((sda) obj, 1);
        Task task = c8fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = x56.c.a(c8fVar.g);
        }
        psb.c(1, new rd1(c8fVar, pxVar, sre.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((oge) k26Var.d.get()).b.incrementAndGet();
        return k26Var;
    }
}
