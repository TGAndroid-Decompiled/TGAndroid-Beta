package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class rzg {
    public static dc6 a() {
        String a;
        cc6 cc6Var = (cc6) bu7.c().a(cc6.class);
        zhg zhgVar = cc6Var.b;
        zhgVar.getClass();
        m9h m9hVar = cc6Var.a;
        dc6 dc6Var = new dc6(zhgVar, m9hVar, (Executor) cc6Var.c.a.get());
        ira iraVar = new ira((byte) 22, false);
        iraVar.d = dc6Var.f;
        nof nofVar = new nof((byte) 13);
        nofVar.c = dc6.f();
        iraVar.e = new b0h(nofVar);
        rz rzVar = new rz(iraVar, 1);
        Task task = m9hVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = sf6.c.a(m9hVar.g);
        }
        kuf.a(1, new cg1(m9hVar, rzVar, dtg.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((zhg) dc6Var.d.get()).b).incrementAndGet();
        return dc6Var;
    }
}
