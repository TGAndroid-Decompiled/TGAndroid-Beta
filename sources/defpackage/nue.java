package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
public abstract class nue {
    public static f16 a() {
        String a;
        e16 e16Var = (e16) ni7.c().a(e16.class);
        eee eeeVar = e16Var.b;
        eeeVar.getClass();
        s5f s5fVar = e16Var.a;
        f16 f16Var = new f16(eeeVar, s5fVar, (Executor) e16Var.c.a.get());
        ?? obj = new Object();
        obj.c = f16Var.f;
        dvd dvdVar = new dvd((byte) 7);
        dvdVar.c = f16.e();
        obj.d = new hwe(dvdVar);
        ry ryVar = new ry((nba) obj, 1);
        Task task = s5fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = s46.c.a(s5fVar.g);
        }
        yqb.c(1, new ee1(s5fVar, ryVar, jpe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 2));
        ((eee) f16Var.d.get()).b.incrementAndGet();
        return f16Var;
    }
}
