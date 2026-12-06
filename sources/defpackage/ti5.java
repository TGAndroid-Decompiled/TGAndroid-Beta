package defpackage;

import java.util.LinkedHashMap;
public final class ti5 implements lr3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ti5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((ui5) this.b).c.removeCallbacks((h0c) this.c);
                return;
            default:
                String str = (String) this.b;
                vn7 vn7Var = (vn7) this.c;
                synchronized (wn7.b) {
                    LinkedHashMap linkedHashMap = wn7.c;
                    wn7 wn7Var = (wn7) linkedHashMap.get(str);
                    if (wn7Var != null) {
                        wn7Var.a.remove(vn7Var);
                        if (wn7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            wn7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
