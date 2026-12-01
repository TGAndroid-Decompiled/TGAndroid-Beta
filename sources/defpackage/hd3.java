package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class hd3 implements h66 {
    public final byte a;
    public final Object b;
    public final Object c;

    public hd3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        pj2 pj2Var = pj2.c;
        Class<?> cls = obj.getClass();
        nj2 nj2Var = (nj2) pj2Var.a.get(cls);
        this.c = nj2Var == null ? pj2Var.a(cls, null) : nj2Var;
    }

    @Override
    public final void b(k66 k66Var, a66 a66Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                qy3 qy3Var = (qy3) obj;
                int i = gd3.a[a66Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        te6.i("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = ps2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new rv((byte) 7), 500L);
                    qy3Var.a.b(qy3Var);
                }
                h66 h66Var = (h66) obj2;
                if (h66Var != null) {
                    h66Var.b(k66Var, a66Var);
                    return;
                }
                return;
            case 1:
                if (a66Var == a66.ON_START) {
                    ((c66) obj).b(this);
                    ((no) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((nj2) obj2).a;
                nj2.a((List) hashMap.get(a66Var), k66Var, a66Var, obj);
                nj2.a((List) hashMap.get(a66.ON_ANY), k66Var, a66Var, obj);
                return;
        }
    }

    public hd3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
