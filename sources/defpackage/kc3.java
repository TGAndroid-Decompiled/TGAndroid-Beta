package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class kc3 implements h46 {
    public final byte a;
    public final Object b;
    public final Object c;

    public kc3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        vi2 vi2Var = vi2.c;
        Class<?> cls = obj.getClass();
        ti2 ti2Var = (ti2) vi2Var.a.get(cls);
        this.c = ti2Var == null ? vi2Var.a(cls, null) : ti2Var;
    }

    @Override
    public final void b(k46 k46Var, a46 a46Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                qx3 qx3Var = (qx3) obj;
                int i = jc3.a[a46Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        kr5.i("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = vr2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new sv((byte) 7), 500L);
                    qx3Var.a.b(qx3Var);
                }
                h46 h46Var = (h46) obj2;
                if (h46Var != null) {
                    h46Var.b(k46Var, a46Var);
                    return;
                }
                return;
            case 1:
                if (a46Var == a46.ON_START) {
                    ((c46) obj).b(this);
                    ((oo) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((ti2) obj2).a;
                ti2.a((List) hashMap.get(a46Var), k46Var, a46Var, obj);
                ti2.a((List) hashMap.get(a46.ON_ANY), k46Var, a46Var, obj);
                return;
        }
    }

    public kc3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
