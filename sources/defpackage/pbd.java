package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;
public abstract class pbd extends TLObject {
    public final boolean equals(Object obj) {
        if (obj instanceof pbd) {
            pbd pbdVar = (pbd) obj;
            if (getClass() == pbdVar.getClass()) {
                if (this instanceof rbd) {
                    rbd rbdVar = (rbd) this;
                    rbd rbdVar2 = (rbd) pbdVar;
                    if (TLObject.hasFlag(rbdVar.flags, 1) != TLObject.hasFlag(rbdVar2.flags, 1) || rbdVar.old_price != rbdVar2.old_price || rbdVar.new_price != rbdVar2.new_price) {
                        return false;
                    }
                } else if (this instanceof vbd) {
                    vbd vbdVar = (vbd) this;
                    vbd vbdVar2 = (vbd) pbdVar;
                    if (!TextUtils.equals(vbdVar.offer_address, vbdVar2.offer_address) || !TextUtils.equals(vbdVar.counterparty_address, vbdVar2.counterparty_address) || vbdVar.price != vbdVar2.price || vbdVar.amount != vbdVar2.amount || vbdVar.service_fee != vbdVar2.service_fee || vbdVar.expires_at != vbdVar2.expires_at) {
                        return false;
                    }
                } else if (this instanceof tbd) {
                    tbd tbdVar = (tbd) this;
                    tbd tbdVar2 = (tbd) pbdVar;
                    if (tbdVar.buyer != tbdVar2.buyer || !TextUtils.equals(tbdVar.offer_address, tbdVar2.offer_address) || !TextUtils.equals(tbdVar.counterparty_address, tbdVar2.counterparty_address) || tbdVar.price != tbdVar2.price || tbdVar.service_fee != tbdVar2.service_fee) {
                        return false;
                    }
                } else if (this instanceof ubd) {
                    ubd ubdVar = (ubd) this;
                    ubd ubdVar2 = (ubd) pbdVar;
                    if (ubdVar.flags != ubdVar2.flags || !TextUtils.equals(ubdVar.offer_address, ubdVar2.offer_address) || !TextUtils.equals(ubdVar.counterparty_address, ubdVar2.counterparty_address) || ubdVar.price != ubdVar2.price || ubdVar.refund_amount != ubdVar2.refund_amount || ubdVar.fine != ubdVar2.fine) {
                        return false;
                    }
                } else if (this instanceof wbd) {
                    wbd wbdVar = (wbd) this;
                    wbd wbdVar2 = (wbd) pbdVar;
                    if (!TextUtils.equals(wbdVar.offer_address, wbdVar2.offer_address) || !TextUtils.equals(wbdVar.counterparty_address, wbdVar2.counterparty_address) || wbdVar.price != wbdVar2.price || wbdVar.refund_amount != wbdVar2.refund_amount) {
                        return false;
                    }
                } else if (this instanceof xbd) {
                    xbd xbdVar = (xbd) this;
                    xbd xbdVar2 = (xbd) pbdVar;
                    if (!TextUtils.equals(xbdVar.offer_address, xbdVar2.offer_address) || !TextUtils.equals(xbdVar.counterparty_address, xbdVar2.counterparty_address) || xbdVar.price != xbdVar2.price || xbdVar.refund_amount != xbdVar2.refund_amount) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        if (this instanceof rbd) {
            rbd rbdVar = (rbd) this;
            return Objects.hash(rbd.class, Boolean.valueOf(TLObject.hasFlag(rbdVar.flags, 1)), Long.valueOf(rbdVar.old_price), Long.valueOf(rbdVar.new_price));
        } else if (this instanceof vbd) {
            vbd vbdVar = (vbd) this;
            return Objects.hash(vbd.class, vbdVar.offer_address, vbdVar.counterparty_address, Long.valueOf(vbdVar.price), Long.valueOf(vbdVar.amount), Long.valueOf(vbdVar.service_fee), Integer.valueOf(vbdVar.expires_at));
        } else if (this instanceof tbd) {
            tbd tbdVar = (tbd) this;
            return Objects.hash(tbd.class, Boolean.valueOf(tbdVar.buyer), tbdVar.offer_address, tbdVar.counterparty_address, Long.valueOf(tbdVar.price), Long.valueOf(tbdVar.service_fee));
        } else if (this instanceof ubd) {
            ubd ubdVar = (ubd) this;
            return Objects.hash(ubd.class, ubdVar.offer_address, ubdVar.counterparty_address, Long.valueOf(ubdVar.price), Long.valueOf(ubdVar.refund_amount), Long.valueOf(ubdVar.fine));
        } else if (this instanceof wbd) {
            wbd wbdVar = (wbd) this;
            return Objects.hash(wbd.class, wbdVar.offer_address, wbdVar.counterparty_address, Long.valueOf(wbdVar.price), Long.valueOf(wbdVar.refund_amount));
        } else if (this instanceof xbd) {
            xbd xbdVar = (xbd) this;
            return Objects.hash(xbd.class, xbdVar.offer_address, xbdVar.counterparty_address, Long.valueOf(xbdVar.price), Long.valueOf(xbdVar.refund_amount));
        } else {
            return getClass().hashCode();
        }
    }
}
