package defpackage;

import java.util.LinkedHashMap;
public final class jh5 implements kq3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public jh5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((kh5) this.b).c.removeCallbacks((nxb) this.c);
                return;
            default:
                String str = (String) this.b;
                nm7 nm7Var = (nm7) this.c;
                synchronized (om7.b) {
                    LinkedHashMap linkedHashMap = om7.c;
                    om7 om7Var = (om7) linkedHashMap.get(str);
                    if (om7Var != null) {
                        om7Var.a.remove(nm7Var);
                        if (om7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            om7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
