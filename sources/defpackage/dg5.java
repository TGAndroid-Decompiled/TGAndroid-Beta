package defpackage;

import java.util.LinkedHashMap;
public final class dg5 implements lq3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public dg5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((eg5) this.b).c.removeCallbacks((pvb) this.c);
                return;
            default:
                String str = (String) this.b;
                hl7 hl7Var = (hl7) this.c;
                synchronized (il7.b) {
                    LinkedHashMap linkedHashMap = il7.c;
                    il7 il7Var = (il7) linkedHashMap.get(str);
                    if (il7Var != null) {
                        il7Var.a.remove(hl7Var);
                        if (il7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            il7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
