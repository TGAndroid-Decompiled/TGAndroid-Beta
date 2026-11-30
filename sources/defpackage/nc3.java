package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class nc3 implements k56 {
    public final byte a;
    public final Object b;
    public final Object c;

    public nc3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        wi2 wi2Var = wi2.c;
        Class<?> cls = obj.getClass();
        ui2 ui2Var = (ui2) wi2Var.a.get(cls);
        this.c = ui2Var == null ? wi2Var.a(cls, null) : ui2Var;
    }

    @Override
    public final void b(n56 n56Var, d56 d56Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                tx3 tx3Var = (tx3) obj;
                int i = mc3.a[d56Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        wd6.i("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = wr2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new sv((byte) 7), 500L);
                    tx3Var.a.b(tx3Var);
                }
                k56 k56Var = (k56) obj2;
                if (k56Var != null) {
                    k56Var.b(n56Var, d56Var);
                    return;
                }
                return;
            case 1:
                if (d56Var == d56.ON_START) {
                    ((f56) obj).b(this);
                    ((oo) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((ui2) obj2).a;
                ui2.a((List) hashMap.get(d56Var), n56Var, d56Var, obj);
                ui2.a((List) hashMap.get(d56.ON_ANY), n56Var, d56Var, obj);
                return;
        }
    }

    public nc3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
