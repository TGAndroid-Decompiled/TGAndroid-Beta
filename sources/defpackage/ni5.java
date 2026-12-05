package defpackage;

import java.util.LinkedHashMap;
public final class ni5 implements gr3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ni5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((oi5) this.b).c.removeCallbacks((a0c) this.c);
                return;
            default:
                String str = (String) this.b;
                pn7 pn7Var = (pn7) this.c;
                synchronized (qn7.b) {
                    LinkedHashMap linkedHashMap = qn7.c;
                    qn7 qn7Var = (qn7) linkedHashMap.get(str);
                    if (qn7Var != null) {
                        qn7Var.a.remove(pn7Var);
                        if (qn7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            qn7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
