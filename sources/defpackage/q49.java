package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class q49 {
    public final Context a;
    public final wzb b;
    public final int c;
    public final wzb d;
    public final wzb e;
    public boolean f;

    public q49(Context context, ixc ixcVar) {
        context.getClass();
        ixcVar.getClass();
        this.a = context;
        this.b = new wzb(new y05(this) {
            public final q49 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                q49 q49Var = this.b;
                switch (b) {
                    case 0:
                        return ((s49) q49Var.e.getValue()).a;
                    default:
                        return t4.f(q49Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new wzb(new xu2(ixcVar, (byte) 2));
        this.e = new wzb(new y05(this) {
            public final q49 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                q49 q49Var = this.b;
                switch (b) {
                    case 0:
                        return ((s49) q49Var.e.getValue()).a;
                    default:
                        return t4.f(q49Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        wzb wzbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new o49(Process.myPid(), (String) wzbVar.getValue()));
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
            return x94.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new o49(Process.myPid(), (String) wzbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
