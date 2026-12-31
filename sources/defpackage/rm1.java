package defpackage;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
import org.telegram.tgnet.TLObject;
public final class rm1 implements Predicate {
    public final byte a;
    public final Object b;

    public rm1(Object obj, byte b) {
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
                return ((wu1) obj2).y8((fec) obj);
            case 1:
                TLObject tLObject = (TLObject) obj2;
                z77 z77Var = (z77) obj;
                if (tLObject instanceof s8d) {
                    if (z77Var.k.from_id.user_id != ((s8d) tLObject).id) {
                        return false;
                    }
                } else if (!(tLObject instanceof iqb) || z77Var.k.from_id.user_id != ((iqb) tLObject).id) {
                    return false;
                }
                return true;
            case 2:
                h4c h4cVar = (h4c) obj2;
                bnc bncVar = ((z77) obj).k.from_id;
                if (h4cVar == null) {
                    if (bncVar != null) {
                        return false;
                    }
                } else if (bncVar == null) {
                    return false;
                } else {
                    if ((h4cVar instanceof n4c) && (bncVar instanceof unc)) {
                        if (h4cVar.chat_id != bncVar.chat_id) {
                            return false;
                        }
                    } else if ((h4cVar instanceof j4c) && (bncVar instanceof snc)) {
                        if (h4cVar.channel_id != bncVar.channel_id) {
                            return false;
                        }
                    } else if (!(h4cVar instanceof r4c) || !(bncVar instanceof wnc) || h4cVar.user_id != bncVar.user_id) {
                        return false;
                    }
                }
                return true;
            default:
                d25 d25Var = (d25) obj2;
                fwc fwcVar = (fwc) obj;
                if (fwcVar instanceof nxc) {
                    z = d25Var.U1.disallow_unique_stargifts;
                } else {
                    boolean z2 = fwcVar.limited;
                    ivb ivbVar = d25Var.U1;
                    if (z2) {
                        if (ivbVar.disallow_limited_stargifts && (!fwcVar.can_upgrade || ivbVar.disallow_unique_stargifts)) {
                            return false;
                        }
                        return true;
                    }
                    z = ivbVar.disallow_unlimited_stargifts;
                }
                return !z;
        }
    }
}
