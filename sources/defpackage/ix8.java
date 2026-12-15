package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ix8 {
    public final Context a;
    public final arb b;
    public final int c;
    public final arb d;
    public final arb e;
    public boolean f;

    public ix8(Context context, inc incVar) {
        context.getClass();
        incVar.getClass();
        this.a = context;
        this.b = new arb(new tv4(this) {
            public final ix8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                ix8 ix8Var = this.b;
                switch (b) {
                    case 0:
                        return ((jx8) ix8Var.e.getValue()).a;
                    default:
                        return t4.g(ix8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new arb(new rs2(incVar, (byte) 2));
        this.e = new arb(new tv4(this) {
            public final ix8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                ix8 ix8Var = this.b;
                switch (b) {
                    case 0:
                        return ((jx8) ix8Var.e.getValue()).a;
                    default:
                        return t4.g(ix8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        arb arbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new gx8(Process.myPid(), (String) arbVar.getValue()));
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
            return z54.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new gx8(Process.myPid(), (String) arbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
