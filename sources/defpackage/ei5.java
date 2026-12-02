package defpackage;

import java.util.LinkedHashMap;
public final class ei5 implements fr3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ei5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((fi5) this.b).c.removeCallbacks((lyb) this.c);
                return;
            default:
                String str = (String) this.b;
                en7 en7Var = (en7) this.c;
                synchronized (fn7.b) {
                    LinkedHashMap linkedHashMap = fn7.c;
                    fn7 fn7Var = (fn7) linkedHashMap.get(str);
                    if (fn7Var != null) {
                        fn7Var.a.remove(en7Var);
                        if (fn7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            fn7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
