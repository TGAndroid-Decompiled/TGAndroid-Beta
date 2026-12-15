package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class fx8 {
    public final Context a;
    public final uqb b;
    public final int c;
    public final uqb d;
    public final uqb e;
    public boolean f;

    public fx8(Context context, dnc dncVar) {
        context.getClass();
        dncVar.getClass();
        this.a = context;
        this.b = new uqb(new qv4(this) {
            public final fx8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                fx8 fx8Var = this.b;
                switch (b) {
                    case 0:
                        return ((gx8) fx8Var.e.getValue()).a;
                    default:
                        return t4.g(fx8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new uqb(new rs2(dncVar, (byte) 2));
        this.e = new uqb(new qv4(this) {
            public final fx8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                fx8 fx8Var = this.b;
                switch (b) {
                    case 0:
                        return ((gx8) fx8Var.e.getValue()).a;
                    default:
                        return t4.g(fx8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        uqb uqbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new dx8(Process.myPid(), (String) uqbVar.getValue()));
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
            return y54.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new dx8(Process.myPid(), (String) uqbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
