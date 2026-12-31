package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class b2i {
    public static x26 a() {
        String a;
        w26 w26Var = (w26) xj7.c().a(w26.class);
        pjh pjhVar = w26Var.b;
        pjhVar.getClass();
        bbi bbiVar = w26Var.a;
        x26 x26Var = new x26(pjhVar, bbiVar, (Executor) w26Var.c.a.get());
        sca scaVar = new sca((byte) 24, false);
        scaVar.d = x26Var.f;
        ?? obj = new Object();
        obj.b = x26.i();
        scaVar.e = new q1i(obj);
        yy yyVar = new yy(scaVar, 1);
        Task task = bbiVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = j66.c.a(bbiVar.g);
        }
        emg.a(1, new fe1(bbiVar, yyVar, suh.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((pjh) x26Var.d.get()).b).incrementAndGet();
        return x26Var;
    }
}
