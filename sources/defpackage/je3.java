package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class je3 implements w86 {
    public final byte a;
    public final Object b;
    public final Object c;

    public je3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        lk2 lk2Var = lk2.c;
        Class<?> cls = obj.getClass();
        jk2 jk2Var = (jk2) lk2Var.a.get(cls);
        this.c = jk2Var == null ? lk2Var.a(cls, null) : jk2Var;
    }

    @Override
    public final void b(z86 z86Var, p86 p86Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                sz3 sz3Var = (sz3) obj;
                int i = ie3.a[p86Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        ih6.i("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = qt2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new ow((byte) 7), 500L);
                    sz3Var.a.b(sz3Var);
                }
                w86 w86Var = (w86) obj2;
                if (w86Var != null) {
                    w86Var.b(z86Var, p86Var);
                    return;
                }
                return;
            case 1:
                if (p86Var == p86.ON_START) {
                    ((r86) obj).b(this);
                    ((np) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((jk2) obj2).a;
                jk2.a((List) hashMap.get(p86Var), z86Var, p86Var, obj);
                jk2.a((List) hashMap.get(p86.ON_ANY), z86Var, p86Var, obj);
                return;
        }
    }

    public je3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
