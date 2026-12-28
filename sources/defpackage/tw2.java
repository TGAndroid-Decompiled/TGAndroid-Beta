package defpackage;

import java.text.Collator;
import java.util.Comparator;
public final class tw2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public tw2(Object obj, Collator collator, byte b) {
        this.a = b;
        this.c = obj;
        this.b = collator;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Collator collator = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hx2 hx2Var = (hx2) obj3;
                return collator.compare(n6f.k(hx2Var.getMessagesController().b2(Long.valueOf(((rxb) obj).user_id)), true), n6f.k(hx2Var.getMessagesController().b2(Long.valueOf(((rxb) obj2).user_id)), true));
            default:
                xo6 xo6Var = (xo6) obj3;
                return collator.compare(n6f.k((qzc) xo6Var.f(((rxb) obj).user_id), true), n6f.k((qzc) xo6Var.f(((rxb) obj2).user_id), true));
        }
    }
}
