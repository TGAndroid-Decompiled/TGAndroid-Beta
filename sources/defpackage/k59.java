package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class k59 {
    public final Context a;
    public final w0c b;
    public final int c;
    public final w0c d;
    public final w0c e;
    public boolean f;

    public k59(Context context, whe wheVar) {
        context.getClass();
        wheVar.getClass();
        this.a = context;
        this.b = new w0c(new u05(this) {
            public final k59 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                k59 k59Var = this.b;
                switch (b) {
                    case 0:
                        return ((m59) k59Var.e.getValue()).a;
                    default:
                        return t4.f(k59Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new w0c(new ru2(wheVar, (byte) 2));
        this.e = new w0c(new u05(this) {
            public final k59 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                k59 k59Var = this.b;
                switch (b) {
                    case 0:
                        return ((m59) k59Var.e.getValue()).a;
                    default:
                        return t4.f(k59Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        w0c w0cVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new i59(Process.myPid(), (String) w0cVar.getValue()));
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
            return t94.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new i59(Process.myPid(), (String) w0cVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
