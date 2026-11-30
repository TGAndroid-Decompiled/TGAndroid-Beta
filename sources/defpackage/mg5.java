package defpackage;

import java.util.LinkedHashMap;
public final class mg5 implements rp3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public mg5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((ng5) this.b).c.removeCallbacks((kwb) this.c);
                return;
            default:
                String str = (String) this.b;
                ol7 ol7Var = (ol7) this.c;
                synchronized (pl7.b) {
                    LinkedHashMap linkedHashMap = pl7.c;
                    pl7 pl7Var = (pl7) linkedHashMap.get(str);
                    if (pl7Var != null) {
                        pl7Var.a.remove(ol7Var);
                        if (pl7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            pl7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
