package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class cx8 {
    public final Context a;
    public final nqb b;
    public final int c;
    public final nqb d;
    public final nqb e;
    public boolean f;

    public cx8(Context context, wmc wmcVar) {
        context.getClass();
        wmcVar.getClass();
        this.a = context;
        this.b = new nqb(new ov4(this) {
            public final cx8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                cx8 cx8Var = this.b;
                switch (b) {
                    case 0:
                        return ((dx8) cx8Var.e.getValue()).a;
                    default:
                        return t4.g(cx8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new nqb(new rs2(wmcVar, (byte) 2));
        this.e = new nqb(new ov4(this) {
            public final cx8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                cx8 cx8Var = this.b;
                switch (b) {
                    case 0:
                        return ((dx8) cx8Var.e.getValue()).a;
                    default:
                        return t4.g(cx8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        nqb nqbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new ax8(Process.myPid(), (String) nqbVar.getValue()));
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
            return w54.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new ax8(Process.myPid(), (String) nqbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
