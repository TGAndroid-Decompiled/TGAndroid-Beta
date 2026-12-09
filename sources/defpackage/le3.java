package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class le3 implements y86 {
    public final byte a;
    public final Object b;
    public final Object c;

    public le3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        lk2 lk2Var = lk2.c;
        Class<?> cls = obj.getClass();
        jk2 jk2Var = (jk2) lk2Var.a.get(cls);
        this.c = jk2Var == null ? lk2Var.a(cls, null) : jk2Var;
    }

    @Override
    public final void b(b96 b96Var, r86 r86Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                uz3 uz3Var = (uz3) obj;
                int i = ke3.a[r86Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        jh6.j("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = rt2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new pw((byte) 7), 500L);
                    uz3Var.a.b(uz3Var);
                }
                y86 y86Var = (y86) obj2;
                if (y86Var != null) {
                    y86Var.b(b96Var, r86Var);
                    return;
                }
                return;
            case 1:
                if (r86Var == r86.ON_START) {
                    ((t86) obj).b(this);
                    ((np) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((jk2) obj2).a;
                jk2.a((List) hashMap.get(r86Var), b96Var, r86Var, obj);
                jk2.a((List) hashMap.get(r86.ON_ANY), b96Var, r86Var, obj);
                return;
        }
    }

    public le3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
