package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class lx2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public lx2(Object obj, Collator collator, byte b) {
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
                yx2 yx2Var = (yx2) obj3;
                return collator.compare(moc.k(yx2Var.getMessagesController().Z1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), moc.k(yx2Var.getMessagesController().Z1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                kp6 kp6Var = (kp6) obj3;
                return collator.compare(moc.k((TLRPC.User) kp6Var.f(((TLRPC.TL_contact) obj).user_id), true), moc.k((TLRPC.User) kp6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
