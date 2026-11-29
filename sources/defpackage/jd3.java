package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class jd3 implements c56 {
    public final byte a;
    public final Object b;
    public final Object c;

    public jd3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        uj2 uj2Var = uj2.c;
        Class<?> cls = obj.getClass();
        sj2 sj2Var = (sj2) uj2Var.a.get(cls);
        this.c = sj2Var == null ? uj2Var.a(cls, null) : sj2Var;
    }

    @Override
    public final void b(f56 f56Var, v46 v46Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ny3 ny3Var = (ny3) obj;
                int i = id3.a[v46Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        no5.i("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = ss2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new sw((byte) 7), 500L);
                    ny3Var.a.b(ny3Var);
                }
                c56 c56Var = (c56) obj2;
                if (c56Var != null) {
                    c56Var.b(f56Var, v46Var);
                    return;
                }
                return;
            case 1:
                if (v46Var == v46.ON_START) {
                    ((x46) obj).b(this);
                    ((op) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((sj2) obj2).a;
                sj2.a((List) hashMap.get(v46Var), f56Var, v46Var, obj);
                sj2.a((List) hashMap.get(v46.ON_ANY), f56Var, v46Var, obj);
                return;
        }
    }

    public jd3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
