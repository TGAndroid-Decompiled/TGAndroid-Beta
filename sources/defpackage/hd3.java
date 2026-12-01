package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class hd3 implements i66 {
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
    public final void b(l66 l66Var, b66 b66Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ry3 ry3Var = (ry3) obj;
                int i = gd3.a[b66Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        ue6.j("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = ps2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new rv((byte) 7), 500L);
                    ry3Var.a.b(ry3Var);
                }
                i66 i66Var = (i66) obj2;
                if (i66Var != null) {
                    i66Var.b(l66Var, b66Var);
                    return;
                }
                return;
            case 1:
                if (b66Var == b66.ON_START) {
                    ((d66) obj).b(this);
                    ((no) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((nj2) obj2).a;
                nj2.a((List) hashMap.get(b66Var), l66Var, b66Var, obj);
                nj2.a((List) hashMap.get(b66.ON_ANY), l66Var, b66Var, obj);
                return;
        }
    }

    public hd3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
