package defpackage;

import java.util.LinkedHashMap;
public final class op5 implements tu3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public op5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((pp5) this.b).c.removeCallbacks((ibc) this.c);
                return;
            default:
                String str = (String) this.b;
                mv7 mv7Var = (mv7) this.c;
                synchronized (nv7.b) {
                    LinkedHashMap linkedHashMap = nv7.c;
                    nv7 nv7Var = (nv7) linkedHashMap.get(str);
                    if (nv7Var != null) {
                        nv7Var.a.remove(mv7Var);
                        if (nv7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            nv7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
