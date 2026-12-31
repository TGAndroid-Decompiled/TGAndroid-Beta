package defpackage;

import java.text.Collator;
import java.util.Comparator;
public final class fv2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public fv2(Object obj, Collator collator, byte b) {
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
                uv2 uv2Var = (uv2) obj3;
                return collator.compare(iif.k(uv2Var.getMessagesController().b2(Long.valueOf(((jub) obj).user_id)), true), iif.k(uv2Var.getMessagesController().b2(Long.valueOf(((jub) obj2).user_id)), true));
            default:
                bm6 bm6Var = (bm6) obj3;
                return collator.compare(iif.k((s8d) bm6Var.f(((jub) obj).user_id), true), iif.k((s8d) bm6Var.f(((jub) obj2).user_id), true));
        }
    }
}
