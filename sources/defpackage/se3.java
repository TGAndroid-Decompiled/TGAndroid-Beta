package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class se3 implements aa6 {
    public final byte a;
    public final Object b;
    public final Object c;

    public se3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        hk2 hk2Var = hk2.c;
        Class<?> cls = obj.getClass();
        fk2 fk2Var = (fk2) hk2Var.a.get(cls);
        this.c = fk2Var == null ? hk2Var.a(cls, null) : fk2Var;
    }

    @Override
    public final void b(da6 da6Var, t96 t96Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                d14 d14Var = (d14) obj;
                int i = re3.a[t96Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        ji6.l("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = ot2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new bx((byte) 7), 500L);
                    d14Var.a.b(d14Var);
                }
                aa6 aa6Var = (aa6) obj2;
                if (aa6Var != null) {
                    aa6Var.b(da6Var, t96Var);
                    return;
                }
                return;
            case 1:
                if (t96Var == t96.ON_START) {
                    ((v96) obj).b(this);
                    ((aq) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((fk2) obj2).a;
                fk2.a((List) hashMap.get(t96Var), da6Var, t96Var, obj);
                fk2.a((List) hashMap.get(t96.ON_ANY), da6Var, t96Var, obj);
                return;
        }
    }

    public se3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
