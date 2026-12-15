package defpackage;

import java.util.LinkedHashMap;
public final class tk5 implements ds3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public tk5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((uk5) this.b).c.removeCallbacks((v2c) this.c);
                return;
            default:
                String str = (String) this.b;
                op7 op7Var = (op7) this.c;
                synchronized (pp7.b) {
                    LinkedHashMap linkedHashMap = pp7.c;
                    pp7 pp7Var = (pp7) linkedHashMap.get(str);
                    if (pp7Var != null) {
                        pp7Var.a.remove(op7Var);
                        if (pp7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            pp7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
