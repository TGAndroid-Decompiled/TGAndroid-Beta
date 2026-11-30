package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class qq8 {
    public final Context a;
    public final jjb b;
    public final int c;
    public final jjb d;
    public final jjb e;
    public boolean f;

    public qq8(Context context, mfc mfcVar) {
        context.getClass();
        mfcVar.getClass();
        this.a = context;
        this.b = new jjb(new ps4(this) {
            public final qq8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                qq8 qq8Var = this.b;
                switch (b) {
                    case 0:
                        return ((sq8) qq8Var.e.getValue()).a;
                    default:
                        return t4.f(qq8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new jjb(new pq2(mfcVar, (byte) 2));
        this.e = new jjb(new ps4(this) {
            public final qq8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                qq8 qq8Var = this.b;
                switch (b) {
                    case 0:
                        return ((sq8) qq8Var.e.getValue()).a;
                    default:
                        return t4.f(qq8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        jjb jjbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new oq8(Process.myPid(), (String) jjbVar.getValue()));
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
            return h34.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new oq8(Process.myPid(), (String) jjbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
