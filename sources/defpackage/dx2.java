package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class dx2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public dx2(Object obj, Collator collator, byte b) {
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
                sx2 sx2Var = (sx2) obj3;
                return collator.compare(bkc.k(sx2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), bkc.k(sx2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                wn6 wn6Var = (wn6) obj3;
                return collator.compare(bkc.k((TLRPC.User) wn6Var.f(((TLRPC.TL_contact) obj).user_id), true), bkc.k((TLRPC.User) wn6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
