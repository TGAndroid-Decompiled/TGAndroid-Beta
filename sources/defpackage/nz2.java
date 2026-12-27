package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class nz2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public nz2(Object obj, Collator collator, byte b) {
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
                b03 b03Var = (b03) obj3;
                return collator.compare(zfe.k(b03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), zfe.k(b03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                fv6 fv6Var = (fv6) obj3;
                return collator.compare(zfe.k((TLRPC.User) fv6Var.f(((TLRPC.TL_contact) obj).user_id), true), zfe.k((TLRPC.User) fv6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
