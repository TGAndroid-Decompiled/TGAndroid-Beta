package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class dw8 {
    public final Context a;
    public final cpb b;
    public final int c;
    public final cpb d;
    public final cpb e;
    public boolean f;

    public dw8(Context context, dlc dlcVar) {
        context.getClass();
        dlcVar.getClass();
        this.a = context;
        this.b = new cpb(new bv4(this) {
            public final dw8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                dw8 dw8Var = this.b;
                switch (b) {
                    case 0:
                        return ((ew8) dw8Var.e.getValue()).a;
                    default:
                        return t4.g(dw8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new cpb(new fs2(dlcVar, (byte) 2));
        this.e = new cpb(new bv4(this) {
            public final dw8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                dw8 dw8Var = this.b;
                switch (b) {
                    case 0:
                        return ((ew8) dw8Var.e.getValue()).a;
                    default:
                        return t4.g(dw8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        cpb cpbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new bw8(Process.myPid(), (String) cpbVar.getValue()));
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
            return i54.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new bw8(Process.myPid(), (String) cpbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
