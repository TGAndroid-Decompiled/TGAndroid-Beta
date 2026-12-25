package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class tz2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public tz2(Object obj, Collator collator, byte b) {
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
                h03 h03Var = (h03) obj3;
                return collator.compare(lvc.k(h03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), lvc.k(h03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                jv6 jv6Var = (jv6) obj3;
                return collator.compare(lvc.k((TLRPC.User) jv6Var.f(((TLRPC.TL_contact) obj).user_id), true), lvc.k((TLRPC.User) jv6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
