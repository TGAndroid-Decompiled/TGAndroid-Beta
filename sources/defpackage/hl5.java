package defpackage;

import java.util.LinkedHashMap;
public final class hl5 implements hs3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public hl5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((il5) this.b).c.removeCallbacks((p5c) this.c);
                return;
            default:
                String str = (String) this.b;
                tq7 tq7Var = (tq7) this.c;
                synchronized (uq7.b) {
                    LinkedHashMap linkedHashMap = uq7.c;
                    uq7 uq7Var = (uq7) linkedHashMap.get(str);
                    if (uq7Var != null) {
                        uq7Var.a.remove(tq7Var);
                        if (uq7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            uq7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
