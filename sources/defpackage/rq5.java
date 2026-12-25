package defpackage;

import java.util.LinkedHashMap;
public final class rq5 implements yv3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public rq5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((sq5) this.b).c.removeCallbacks((dcc) this.c);
                return;
            default:
                String str = (String) this.b;
                jw7 jw7Var = (jw7) this.c;
                synchronized (kw7.b) {
                    LinkedHashMap linkedHashMap = kw7.c;
                    kw7 kw7Var = (kw7) linkedHashMap.get(str);
                    if (kw7Var != null) {
                        kw7Var.a.remove(jw7Var);
                        if (kw7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            kw7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
