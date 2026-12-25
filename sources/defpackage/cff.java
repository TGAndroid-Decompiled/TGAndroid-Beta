package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class cff {
    public static ic6 a() {
        String a;
        hc6 hc6Var = (hc6) rt7.c().a(hc6.class);
        kxe kxeVar = hc6Var.b;
        kxeVar.getClass();
        xof xofVar = hc6Var.a;
        ic6 ic6Var = new ic6(kxeVar, xofVar, (Executor) hc6Var.c.a.get());
        fld fldVar = new fld((byte) 21, false);
        fldVar.d = ic6Var.f;
        x3e x3eVar = new x3e((byte) 13);
        x3eVar.c = ic6.f();
        fldVar.e = new mff(x3eVar);
        tz tzVar = new tz(fldVar, 1);
        Task task = xofVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = xf6.c.a(xofVar.g);
        }
        u9e.a(1, new gg1(xofVar, tzVar, o8f.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((kxe) ic6Var.d.get()).b).incrementAndGet();
        return ic6Var;
    }
}
