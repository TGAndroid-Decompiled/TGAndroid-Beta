package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class nh3 implements cg6 {
    public final byte a;
    public final Object b;
    public final Object c;

    public nh3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        vm2 vm2Var = vm2.c;
        Class<?> cls = obj.getClass();
        tm2 tm2Var = (tm2) vm2Var.a.get(cls);
        this.c = tm2Var == null ? vm2Var.a(cls, null) : tm2Var;
    }

    @Override
    public final void b(fg6 fg6Var, vf6 vf6Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                g44 g44Var = (g44) obj;
                int i = mh3.a[vf6Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        po6.j("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = dw2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new px((byte) 7), 500L);
                    g44Var.a.b(g44Var);
                }
                cg6 cg6Var = (cg6) obj2;
                if (cg6Var != null) {
                    cg6Var.b(fg6Var, vf6Var);
                    return;
                }
                return;
            case 1:
                if (vf6Var == vf6.ON_START) {
                    ((xf6) obj).b(this);
                    ((nq) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((tm2) obj2).a;
                tm2.a((List) hashMap.get(vf6Var), fg6Var, vf6Var, obj);
                tm2.a((List) hashMap.get(vf6.ON_ANY), fg6Var, vf6Var, obj);
                return;
        }
    }

    public nh3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
