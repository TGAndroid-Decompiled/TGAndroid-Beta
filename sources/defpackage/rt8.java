package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class rt8 {
    public final Context a;
    public final omb b;
    public final int c;
    public final omb d;
    public final omb e;
    public boolean f;

    public rt8(Context context, vic vicVar) {
        context.getClass();
        vicVar.getClass();
        this.a = context;
        this.b = new omb(new ju4(this) {
            public final rt8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                rt8 rt8Var = this.b;
                switch (b) {
                    case 0:
                        return ((tt8) rt8Var.e.getValue()).a;
                    default:
                        return t4.f(rt8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new omb(new wr2(vicVar, (byte) 2));
        this.e = new omb(new ju4(this) {
            public final rt8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                rt8 rt8Var = this.b;
                switch (b) {
                    case 0:
                        return ((tt8) rt8Var.e.getValue()).a;
                    default:
                        return t4.f(rt8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        omb ombVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new pt8(Process.myPid(), (String) ombVar.getValue()));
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
            return b54.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new pt8(Process.myPid(), (String) ombVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
