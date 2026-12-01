package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class aw2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public aw2(Object obj, Collator collator, byte b) {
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
                pw2 pw2Var = (pw2) obj3;
                return collator.compare(ogc.k(pw2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), ogc.k(pw2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                gl6 gl6Var = (gl6) obj3;
                return collator.compare(ogc.k((TLRPC.User) gl6Var.f(((TLRPC.TL_contact) obj).user_id), true), ogc.k((TLRPC.User) gl6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
