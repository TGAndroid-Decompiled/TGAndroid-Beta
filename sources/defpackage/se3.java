package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class se3 implements ja6 {
    public final byte a;
    public final Object b;
    public final Object c;

    public se3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        xk2 xk2Var = xk2.c;
        Class<?> cls = obj.getClass();
        vk2 vk2Var = (vk2) xk2Var.a.get(cls);
        this.c = vk2Var == null ? xk2Var.a(cls, null) : vk2Var;
    }

    @Override
    public final void b(ma6 ma6Var, ca6 ca6Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                j04 j04Var = (j04) obj;
                int i = re3.a[ca6Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        vi6.i("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = au2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new pw((byte) 7), 500L);
                    j04Var.a.b(j04Var);
                }
                ja6 ja6Var = (ja6) obj2;
                if (ja6Var != null) {
                    ja6Var.b(ma6Var, ca6Var);
                    return;
                }
                return;
            case 1:
                if (ca6Var == ca6.ON_START) {
                    ((ea6) obj).b(this);
                    ((op) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((vk2) obj2).a;
                vk2.a((List) hashMap.get(ca6Var), ma6Var, ca6Var, obj);
                vk2.a((List) hashMap.get(ca6.ON_ANY), ma6Var, ca6Var, obj);
                return;
        }
    }

    public se3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
