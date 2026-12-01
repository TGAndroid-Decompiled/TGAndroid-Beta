package defpackage;

import java.util.LinkedHashMap;
public final class kh5 implements lq3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public kh5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((lh5) this.b).c.removeCallbacks((qxb) this.c);
                return;
            default:
                String str = (String) this.b;
                om7 om7Var = (om7) this.c;
                synchronized (pm7.b) {
                    LinkedHashMap linkedHashMap = pm7.c;
                    pm7 pm7Var = (pm7) linkedHashMap.get(str);
                    if (pm7Var != null) {
                        pm7Var.a.remove(om7Var);
                        if (pm7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            pm7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
