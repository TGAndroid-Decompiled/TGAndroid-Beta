package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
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
                ix2 ix2Var = (ix2) obj3;
                return collator.compare(lhc.k(ix2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), lhc.k(ix2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                zl6 zl6Var = (zl6) obj3;
                return collator.compare(lhc.k((TLRPC.User) zl6Var.f(((TLRPC.TL_contact) obj).user_id), true), lhc.k((TLRPC.User) zl6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
