package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class bv8 {
    public final Context a;
    public final cob b;
    public final int c;
    public final cob d;
    public final cob e;
    public boolean f;

    public bv8(Context context, lkc lkcVar) {
        context.getClass();
        lkcVar.getClass();
        this.a = context;
        this.b = new cob(new tu4(this) {
            public final bv8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                bv8 bv8Var = this.b;
                switch (b) {
                    case 0:
                        return ((dv8) bv8Var.e.getValue()).a;
                    default:
                        return t4.f(bv8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new cob(new xr2(lkcVar, (byte) 2));
        this.e = new cob(new tu4(this) {
            public final bv8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                bv8 bv8Var = this.b;
                switch (b) {
                    case 0:
                        return ((dv8) bv8Var.e.getValue()).a;
                    default:
                        return t4.f(bv8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        cob cobVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new zu8(Process.myPid(), (String) cobVar.getValue()));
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
            return c54.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new zu8(Process.myPid(), (String) cobVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
