package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class ae3 implements b76 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ae3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        ck2 ck2Var = ck2.c;
        Class<?> cls = obj.getClass();
        ak2 ak2Var = (ak2) ck2Var.a.get(cls);
        this.c = ak2Var == null ? ck2Var.a(cls, null) : ak2Var;
    }

    @Override
    public final void b(e76 e76Var, u66 u66Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                kz3 kz3Var = (kz3) obj;
                int i = zd3.a[u66Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        nf6.i("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = ht2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new ew((byte) 7), 500L);
                    kz3Var.a.b(kz3Var);
                }
                b76 b76Var = (b76) obj2;
                if (b76Var != null) {
                    b76Var.b(e76Var, u66Var);
                    return;
                }
                return;
            case 1:
                if (u66Var == u66.ON_START) {
                    ((w66) obj).b(this);
                    ((ap) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((ak2) obj2).a;
                ak2.a((List) hashMap.get(u66Var), e76Var, u66Var, obj);
                ak2.a((List) hashMap.get(u66.ON_ANY), e76Var, u66Var, obj);
                return;
        }
    }

    public ae3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
