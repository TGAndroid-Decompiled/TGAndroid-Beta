package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class be3 implements d76 {
    public final byte a;
    public final Object b;
    public final Object c;

    public be3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        dk2 dk2Var = dk2.c;
        Class<?> cls = obj.getClass();
        bk2 bk2Var = (bk2) dk2Var.a.get(cls);
        this.c = bk2Var == null ? dk2Var.a(cls, null) : bk2Var;
    }

    @Override
    public final void b(g76 g76Var, w66 w66Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                lz3 lz3Var = (lz3) obj;
                int i = ae3.a[w66Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        pf6.i("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = it2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new fw((byte) 7), 500L);
                    lz3Var.a.b(lz3Var);
                }
                d76 d76Var = (d76) obj2;
                if (d76Var != null) {
                    d76Var.b(g76Var, w66Var);
                    return;
                }
                return;
            case 1:
                if (w66Var == w66.ON_START) {
                    ((y66) obj).b(this);
                    ((bp) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((bk2) obj2).a;
                bk2.a((List) hashMap.get(w66Var), g76Var, w66Var, obj);
                bk2.a((List) hashMap.get(w66.ON_ANY), g76Var, w66Var, obj);
                return;
        }
    }

    public be3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
