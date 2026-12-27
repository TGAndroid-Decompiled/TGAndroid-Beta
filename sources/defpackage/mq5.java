package defpackage;

import java.util.LinkedHashMap;
public final class mq5 implements uv3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public mq5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((nq5) this.b).c.removeCallbacks((rwd) this.c);
                return;
            default:
                String str = (String) this.b;
                tw7 tw7Var = (tw7) this.c;
                synchronized (uw7.b) {
                    LinkedHashMap linkedHashMap = uw7.c;
                    uw7 uw7Var = (uw7) linkedHashMap.get(str);
                    if (uw7Var != null) {
                        uw7Var.a.remove(tw7Var);
                        if (uw7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            uw7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
