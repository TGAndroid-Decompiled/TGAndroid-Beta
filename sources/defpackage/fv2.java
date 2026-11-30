package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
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
                return collator.compare(cec.k(uv2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), cec.k(uv2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                ej6 ej6Var = (ej6) obj3;
                return collator.compare(cec.k((TLRPC.User) ej6Var.f(((TLRPC.TL_contact) obj).user_id), true), cec.k((TLRPC.User) ej6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
