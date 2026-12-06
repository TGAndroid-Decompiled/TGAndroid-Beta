package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class hv8 {
    public final Context a;
    public final kob b;
    public final int c;
    public final kob d;
    public final kob e;
    public boolean f;

    public hv8(Context context, skc skcVar) {
        context.getClass();
        skcVar.getClass();
        this.a = context;
        this.b = new kob(new yu4(this) {
            public final hv8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                hv8 hv8Var = this.b;
                switch (b) {
                    case 0:
                        return ((iv8) hv8Var.e.getValue()).a;
                    default:
                        return t4.g(hv8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new kob(new bs2(skcVar, (byte) 2));
        this.e = new kob(new yu4(this) {
            public final hv8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                hv8 hv8Var = this.b;
                switch (b) {
                    case 0:
                        return ((iv8) hv8Var.e.getValue()).a;
                    default:
                        return t4.g(hv8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        kob kobVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new fv8(Process.myPid(), (String) kobVar.getValue()));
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
            return g54.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new fv8(Process.myPid(), (String) kobVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
