package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class uw2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public uw2(Object obj, Collator collator, byte b) {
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
                jx2 jx2Var = (jx2) obj3;
                return collator.compare(mhc.k(jx2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), mhc.k(jx2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                bm6 bm6Var = (bm6) obj3;
                return collator.compare(mhc.k((TLRPC.User) bm6Var.f(((TLRPC.TL_contact) obj).user_id), true), mhc.k((TLRPC.User) bm6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
