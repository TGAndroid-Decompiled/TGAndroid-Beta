package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class st8 {
    public final Context a;
    public final pmb b;
    public final int c;
    public final pmb d;
    public final pmb e;
    public boolean f;

    public st8(Context context, wic wicVar) {
        context.getClass();
        wicVar.getClass();
        this.a = context;
        this.b = new pmb(new ku4(this) {
            public final st8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                st8 st8Var = this.b;
                switch (b) {
                    case 0:
                        return ((ut8) st8Var.e.getValue()).a;
                    default:
                        return t4.f(st8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new pmb(new wr2(wicVar, (byte) 2));
        this.e = new pmb(new ku4(this) {
            public final st8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                st8 st8Var = this.b;
                switch (b) {
                    case 0:
                        return ((ut8) st8Var.e.getValue()).a;
                    default:
                        return t4.f(st8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        pmb pmbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new qt8(Process.myPid(), (String) pmbVar.getValue()));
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
        Map singletonMap2 = Collections.singletonMap(a(), new qt8(Process.myPid(), (String) pmbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
