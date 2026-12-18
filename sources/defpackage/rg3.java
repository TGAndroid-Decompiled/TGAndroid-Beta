package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class rg3 implements bf6 {
    public final byte a;
    public final Object b;
    public final Object c;

    public rg3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        am2 am2Var = am2.c;
        Class<?> cls = obj.getClass();
        yl2 yl2Var = (yl2) am2Var.a.get(cls);
        this.c = yl2Var == null ? am2Var.a(cls, null) : yl2Var;
    }

    @Override
    public final void b(ef6 ef6Var, ue6 ue6Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                d34 d34Var = (d34) obj;
                int i = qg3.a[ue6Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        nn6.k("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = iv2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new rw((byte) 7), 500L);
                    d34Var.a.b(d34Var);
                }
                bf6 bf6Var = (bf6) obj2;
                if (bf6Var != null) {
                    bf6Var.b(ef6Var, ue6Var);
                    return;
                }
                return;
            case 1:
                if (ue6Var == ue6.ON_START) {
                    ((we6) obj).b(this);
                    ((pp) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((yl2) obj2).a;
                yl2.a((List) hashMap.get(ue6Var), ef6Var, ue6Var, obj);
                yl2.a((List) hashMap.get(ue6.ON_ANY), ef6Var, ue6Var, obj);
                return;
        }
    }

    public rg3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
