package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
public abstract class mxe {
    public static l26 a() {
        String a;
        k26 k26Var = (k26) vj7.c().a(k26.class);
        nge ngeVar = k26Var.b;
        ngeVar.getClass();
        b8f b8fVar = k26Var.a;
        l26 l26Var = new l26(ngeVar, b8fVar, (Executor) k26Var.c.a.get());
        ?? obj = new Object();
        obj.c = l26Var.f;
        mxd mxdVar = new mxd((byte) 7);
        mxdVar.c = l26.e();
        obj.d = new qye(mxdVar);
        px pxVar = new px((rda) obj, 1);
        Task task = b8fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = y56.c.a(b8fVar.g);
        }
        nsb.c(1, new rd1(b8fVar, pxVar, rre.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((nge) l26Var.d.get()).b.incrementAndGet();
        return l26Var;
    }
}
