package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class cd3 implements t66 {
    public final byte a;
    public final Object b;
    public final Object c;

    public cd3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        wi2 wi2Var = wi2.c;
        Class<?> cls = obj.getClass();
        ui2 ui2Var = (ui2) wi2Var.a.get(cls);
        this.c = ui2Var == null ? wi2Var.a(cls, null) : ui2Var;
    }

    @Override
    public final void b(w66 w66Var, m66 m66Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                nz3 nz3Var = (nz3) obj;
                int i = bd3.a[m66Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        qf6.j("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = zr2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new yw((byte) 7), 500L);
                    nz3Var.a.b(nz3Var);
                }
                t66 t66Var = (t66) obj2;
                if (t66Var != null) {
                    t66Var.b(w66Var, m66Var);
                    return;
                }
                return;
            case 1:
                if (m66Var == m66.ON_START) {
                    ((o66) obj).b(this);
                    ((cq) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((ui2) obj2).a;
                ui2.a((List) hashMap.get(m66Var), w66Var, m66Var, obj);
                ui2.a((List) hashMap.get(m66.ON_ANY), w66Var, m66Var, obj);
                return;
        }
    }

    public cd3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
