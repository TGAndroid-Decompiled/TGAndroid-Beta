package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class mw8 {
    public final Context a;
    public final gpb b;
    public final int c;
    public final gpb d;
    public final gpb e;
    public boolean f;

    public mw8(Context context, mlc mlcVar) {
        context.getClass();
        mlcVar.getClass();
        this.a = context;
        this.b = new gpb(new dv4(this) {
            public final mw8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                mw8 mw8Var = this.b;
                switch (b) {
                    case 0:
                        return ((nw8) mw8Var.e.getValue()).a;
                    default:
                        return t4.g(mw8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new gpb(new gs2(mlcVar, (byte) 2));
        this.e = new gpb(new dv4(this) {
            public final mw8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                mw8 mw8Var = this.b;
                switch (b) {
                    case 0:
                        return ((nw8) mw8Var.e.getValue()).a;
                    default:
                        return t4.g(mw8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        gpb gpbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new kw8(Process.myPid(), (String) gpbVar.getValue()));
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
            return k54.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new kw8(Process.myPid(), (String) gpbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
