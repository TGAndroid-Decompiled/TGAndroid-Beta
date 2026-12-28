package defpackage;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class jn1 implements Predicate {
    public final byte a;
    public final Object b;

    public jn1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final Predicate and(Predicate predicate) {
        byte b = this.a;
        return Predicate$CC.$default$and(this, predicate);
    }

    public final Predicate negate() {
        byte b = this.a;
        return Predicate$CC.$default$negate(this);
    }

    public final Predicate or(Predicate predicate) {
        byte b = this.a;
        return Predicate$CC.$default$or(this, predicate);
    }

    @Override
    public final boolean test(Object obj) {
        boolean z;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return ((yv1) obj2).y8((TLRPC.MessageEntity) obj);
            case 1:
                TLObject tLObject = (TLObject) obj2;
                xa7 xa7Var = (xa7) obj;
                if (tLObject instanceof qzc) {
                    if (xa7Var.k.from_id.user_id != ((qzc) tLObject).id) {
                        return false;
                    }
                } else if (!(tLObject instanceof tub) || xa7Var.k.from_id.user_id != ((tub) tLObject).id) {
                    return false;
                }
                return true;
            case 2:
                p5c p5cVar = (p5c) obj2;
                cic cicVar = ((xa7) obj).k.from_id;
                if (p5cVar == null) {
                    if (cicVar != null) {
                        return false;
                    }
                } else if (cicVar == null) {
                    return false;
                } else {
                    if ((p5cVar instanceof v5c) && (cicVar instanceof ric)) {
                        if (p5cVar.chat_id != cicVar.chat_id) {
                            return false;
                        }
                    } else if ((p5cVar instanceof r5c) && (cicVar instanceof pic)) {
                        if (p5cVar.channel_id != cicVar.channel_id) {
                            return false;
                        }
                    } else if (!(p5cVar instanceof z5c) || !(cicVar instanceof tic) || p5cVar.user_id != cicVar.user_id) {
                        return false;
                    }
                }
                return true;
            default:
                w45 w45Var = (w45) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    z = w45Var.U1.disallow_unique_stargifts;
                } else {
                    boolean z2 = starGift.limited;
                    lyb lybVar = w45Var.U1;
                    if (z2) {
                        if (lybVar.disallow_limited_stargifts && (!starGift.can_upgrade || lybVar.disallow_unique_stargifts)) {
                            return false;
                        }
                        return true;
                    }
                    z = lybVar.disallow_unlimited_stargifts;
                }
                return !z;
        }
    }
}
