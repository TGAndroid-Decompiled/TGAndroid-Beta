package defpackage;

import java.util.LinkedHashMap;
public final class di5 implements fr3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public di5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((ei5) this.b).c.removeCallbacks((kyb) this.c);
                return;
            default:
                String str = (String) this.b;
                dn7 dn7Var = (dn7) this.c;
                synchronized (en7.b) {
                    LinkedHashMap linkedHashMap = en7.c;
                    en7 en7Var = (en7) linkedHashMap.get(str);
                    if (en7Var != null) {
                        en7Var.a.remove(dn7Var);
                        if (en7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            en7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
