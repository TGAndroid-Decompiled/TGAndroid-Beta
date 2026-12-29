package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class te3 implements ea6 {
    public final byte a;
    public final Object b;
    public final Object c;

    public te3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        ik2 ik2Var = ik2.c;
        Class<?> cls = obj.getClass();
        gk2 gk2Var = (gk2) ik2Var.a.get(cls);
        this.c = gk2Var == null ? ik2Var.a(cls, null) : gk2Var;
    }

    @Override
    public final void b(ha6 ha6Var, x96 x96Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                e14 e14Var = (e14) obj;
                int i = se3.a[x96Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        ej6.j("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = pt2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new bx((byte) 7), 500L);
                    e14Var.a.b(e14Var);
                }
                ea6 ea6Var = (ea6) obj2;
                if (ea6Var != null) {
                    ea6Var.b(ha6Var, x96Var);
                    return;
                }
                return;
            case 1:
                if (x96Var == x96.ON_START) {
                    ((z96) obj).b(this);
                    ((aq) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((gk2) obj2).a;
                gk2.a((List) hashMap.get(x96Var), ha6Var, x96Var, obj);
                gk2.a((List) hashMap.get(x96.ON_ANY), ha6Var, x96Var, obj);
                return;
        }
    }

    public te3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
