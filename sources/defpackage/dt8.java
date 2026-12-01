package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class dt8 {
    public final Context a;
    public final wlb b;
    public final int c;
    public final wlb d;
    public final wlb e;
    public boolean f;

    public dt8(Context context, bic bicVar) {
        context.getClass();
        bicVar.getClass();
        this.a = context;
        this.b = new wlb(new qt4(this) {
            public final dt8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                dt8 dt8Var = this.b;
                switch (b) {
                    case 0:
                        return ((ft8) dt8Var.e.getValue()).a;
                    default:
                        return t4.f(dt8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new wlb(new jr2(bicVar, (byte) 2));
        this.e = new wlb(new qt4(this) {
            public final dt8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                dt8 dt8Var = this.b;
                switch (b) {
                    case 0:
                        return ((ft8) dt8Var.e.getValue()).a;
                    default:
                        return t4.f(dt8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        wlb wlbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new bt8(Process.myPid(), (String) wlbVar.getValue()));
            int size = linkedHashMap.size();
            if (size != 0) {
                if (size != 1) {
                    return new LinkedHashMap(linkedHashMap);
                }
                Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
                singletonMap.getClass();
                return singletonMap;
            }
            return g44.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new bt8(Process.myPid(), (String) wlbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
