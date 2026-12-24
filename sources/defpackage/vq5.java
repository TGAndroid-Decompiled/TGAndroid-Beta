package defpackage;

import java.util.LinkedHashMap;
public final class vq5 implements aw3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public vq5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((wq5) this.b).c.removeCallbacks((ndc) this.c);
                return;
            default:
                String str = (String) this.b;
                xw7 xw7Var = (xw7) this.c;
                synchronized (yw7.b) {
                    LinkedHashMap linkedHashMap = yw7.c;
                    yw7 yw7Var = (yw7) linkedHashMap.get(str);
                    if (yw7Var != null) {
                        yw7Var.a.remove(xw7Var);
                        if (yw7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            yw7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
