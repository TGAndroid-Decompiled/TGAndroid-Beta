package defpackage;

import java.util.LinkedHashMap;
public final class rk5 implements bs3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public rk5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((sk5) this.b).c.removeCallbacks((n2c) this.c);
                return;
            default:
                String str = (String) this.b;
                lp7 lp7Var = (lp7) this.c;
                synchronized (mp7.b) {
                    LinkedHashMap linkedHashMap = mp7.c;
                    mp7 mp7Var = (mp7) linkedHashMap.get(str);
                    if (mp7Var != null) {
                        mp7Var.a.remove(lp7Var);
                        if (mp7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            mp7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
