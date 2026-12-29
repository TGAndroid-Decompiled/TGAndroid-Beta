package defpackage;

import java.util.LinkedHashMap;
public final class al5 implements us3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public al5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((bl5) this.b).c.removeCallbacks((uqe) this.c);
                return;
            default:
                String str = (String) this.b;
                uq7 uq7Var = (uq7) this.c;
                synchronized (vq7.b) {
                    LinkedHashMap linkedHashMap = vq7.c;
                    vq7 vq7Var = (vq7) linkedHashMap.get(str);
                    if (vq7Var != null) {
                        vq7Var.a.remove(uq7Var);
                        if (vq7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            vq7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
