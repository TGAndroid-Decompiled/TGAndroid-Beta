package defpackage;

import java.util.LinkedHashMap;
public final class if5 implements op3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public if5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((jf5) this.b).c.removeCallbacks((dvb) this.c);
                return;
            default:
                String str = (String) this.b;
                mk7 mk7Var = (mk7) this.c;
                synchronized (nk7.b) {
                    LinkedHashMap linkedHashMap = nk7.c;
                    nk7 nk7Var = (nk7) linkedHashMap.get(str);
                    if (nk7Var != null) {
                        nk7Var.a.remove(mk7Var);
                        if (nk7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            nk7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
