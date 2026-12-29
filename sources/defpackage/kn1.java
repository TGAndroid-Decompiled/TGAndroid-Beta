package defpackage;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class kn1 implements Predicate {
    public final byte a;
    public final Object b;

    public kn1(Object obj, byte b) {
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
                dc7 dc7Var = (dc7) obj;
                if (tLObject instanceof k2d) {
                    if (dc7Var.k.from_id.user_id != ((k2d) tLObject).id) {
                        return false;
                    }
                } else if (!(tLObject instanceof bxb) || dc7Var.k.from_id.user_id != ((bxb) tLObject).id) {
                    return false;
                }
                return true;
            case 2:
                g8c g8cVar = (g8c) obj2;
                ukc ukcVar = ((dc7) obj).k.from_id;
                if (g8cVar == null) {
                    if (ukcVar != null) {
                        return false;
                    }
                } else if (ukcVar == null) {
                    return false;
                } else {
                    if ((g8cVar instanceof m8c) && (ukcVar instanceof jlc)) {
                        if (g8cVar.chat_id != ukcVar.chat_id) {
                            return false;
                        }
                    } else if ((g8cVar instanceof i8c) && (ukcVar instanceof hlc)) {
                        if (g8cVar.channel_id != ukcVar.channel_id) {
                            return false;
                        }
                    } else if (!(g8cVar instanceof q8c) || !(ukcVar instanceof llc) || g8cVar.user_id != ukcVar.user_id) {
                        return false;
                    }
                }
                return true;
            default:
                x45 x45Var = (x45) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    z = x45Var.U1.disallow_unique_stargifts;
                } else {
                    boolean z2 = starGift.limited;
                    t0c t0cVar = x45Var.U1;
                    if (z2) {
                        if (t0cVar.disallow_limited_stargifts && (!starGift.can_upgrade || t0cVar.disallow_unique_stargifts)) {
                            return false;
                        }
                        return true;
                    }
                    z = t0cVar.disallow_unlimited_stargifts;
                }
                return !z;
        }
    }
}
