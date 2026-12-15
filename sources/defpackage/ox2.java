package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class ox2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public ox2(Object obj, Collator collator, byte b) {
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
                by2 by2Var = (by2) obj3;
                return collator.compare(tlc.k(by2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), tlc.k(by2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                uo6 uo6Var = (uo6) obj3;
                return collator.compare(tlc.k((TLRPC.User) uo6Var.f(((TLRPC.TL_contact) obj).user_id), true), tlc.k((TLRPC.User) uo6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
