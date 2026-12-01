package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ct8 {
    public final Context a;
    public final vlb b;
    public final int c;
    public final vlb d;
    public final vlb e;
    public boolean f;

    public ct8(Context context, yhc yhcVar) {
        context.getClass();
        yhcVar.getClass();
        this.a = context;
        this.b = new vlb(new rt4(this) {
            public final ct8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                ct8 ct8Var = this.b;
                switch (b) {
                    case 0:
                        return ((et8) ct8Var.e.getValue()).a;
                    default:
                        return t4.f(ct8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new vlb(new jr2(yhcVar, (byte) 2));
        this.e = new vlb(new rt4(this) {
            public final ct8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                ct8 ct8Var = this.b;
                switch (b) {
                    case 0:
                        return ((et8) ct8Var.e.getValue()).a;
                    default:
                        return t4.f(ct8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        vlb vlbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new at8(Process.myPid(), (String) vlbVar.getValue()));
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
            return h44.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new at8(Process.myPid(), (String) vlbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
