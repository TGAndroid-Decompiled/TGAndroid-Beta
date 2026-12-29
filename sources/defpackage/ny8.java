package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ny8 {
    public final Context a;
    public final grb b;
    public final int c;
    public final grb d;
    public final grb e;
    public boolean f;

    public ny8(Context context, acf acfVar) {
        context.getClass();
        acfVar.getClass();
        this.a = context;
        this.b = new grb(new vw4(this) {
            public final ny8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                ny8 ny8Var = this.b;
                switch (b) {
                    case 0:
                        return ((py8) ny8Var.e.getValue()).a;
                    default:
                        return t4.g(ny8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new grb(new ds2(acfVar, (byte) 2));
        this.e = new grb(new vw4(this) {
            public final ny8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                ny8 ny8Var = this.b;
                switch (b) {
                    case 0:
                        return ((py8) ny8Var.e.getValue()).a;
                    default:
                        return t4.g(ny8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        grb grbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new ly8(Process.myPid(), (String) grbVar.getValue()));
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
            return e64.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new ly8(Process.myPid(), (String) grbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
