package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class sy2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public sy2(Object obj, Collator collator, byte b) {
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
                gz2 gz2Var = (gz2) obj3;
                return collator.compare(muc.k(gz2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), muc.k(gz2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                cu6 cu6Var = (cu6) obj3;
                return collator.compare(muc.k((TLRPC.User) cu6Var.f(((TLRPC.TL_contact) obj).user_id), true), muc.k((TLRPC.User) cu6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
