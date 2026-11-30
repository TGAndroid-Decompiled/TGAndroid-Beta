package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class hv2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public hv2(Object obj, Collator collator, byte b) {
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
                wv2 wv2Var = (wv2) obj3;
                return collator.compare(jfc.k(wv2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), jfc.k(wv2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                ik6 ik6Var = (ik6) obj3;
                return collator.compare(jfc.k((TLRPC.User) ik6Var.f(((TLRPC.TL_contact) obj).user_id), true), jfc.k((TLRPC.User) ik6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
