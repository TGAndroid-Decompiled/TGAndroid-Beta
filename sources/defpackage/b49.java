package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class b49 {
    public final Context a;
    public final bzb b;
    public final int c;
    public final bzb d;
    public final bzb e;
    public boolean f;

    public b49(Context context, ewc ewcVar) {
        context.getClass();
        ewcVar.getClass();
        this.a = context;
        this.b = new bzb(new vz4(this) {
            public final b49 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                b49 b49Var = this.b;
                switch (b) {
                    case 0:
                        return ((c49) b49Var.e.getValue()).a;
                    default:
                        return t4.g(b49Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new bzb(new wt2(ewcVar, (byte) 2));
        this.e = new bzb(new vz4(this) {
            public final b49 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                b49 b49Var = this.b;
                switch (b) {
                    case 0:
                        return ((c49) b49Var.e.getValue()).a;
                    default:
                        return t4.g(b49Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        bzb bzbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new z39(Process.myPid(), (String) bzbVar.getValue()));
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
            return s84.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new z39(Process.myPid(), (String) bzbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
