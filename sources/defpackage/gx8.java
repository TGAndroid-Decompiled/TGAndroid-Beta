package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class gx8 {
    public final Context a;
    public final yqb b;
    public final int c;
    public final yqb d;
    public final yqb e;
    public boolean f;

    public gx8(Context context, fnc fncVar) {
        context.getClass();
        fncVar.getClass();
        this.a = context;
        this.b = new yqb(new rv4(this) {
            public final gx8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                gx8 gx8Var = this.b;
                switch (b) {
                    case 0:
                        return ((hx8) gx8Var.e.getValue()).a;
                    default:
                        return t4.g(gx8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new yqb(new rs2(fncVar, (byte) 2));
        this.e = new yqb(new rv4(this) {
            public final gx8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                gx8 gx8Var = this.b;
                switch (b) {
                    case 0:
                        return ((hx8) gx8Var.e.getValue()).a;
                    default:
                        return t4.g(gx8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        yqb yqbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new ex8(Process.myPid(), (String) yqbVar.getValue()));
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
        Map singletonMap2 = Collections.singletonMap(a(), new ex8(Process.myPid(), (String) yqbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
