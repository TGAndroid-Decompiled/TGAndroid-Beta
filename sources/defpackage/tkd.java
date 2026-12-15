package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class tkd extends xed implements IInterface {
    public tkd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(yse yseVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                gae gaeVar = (gae) wwd.a(parcel, gae.CREATOR);
                throw n4c.m(parcel);
            case 3:
                qqe qqeVar = (qqe) wwd.a(parcel, qqe.CREATOR);
                throw n4c.m(parcel);
            case 4:
                jbe jbeVar = (jbe) wwd.a(parcel, jbe.CREATOR);
                throw n4c.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) wwd.a(parcel, DataHolder.CREATOR);
                throw n4c.m(parcel);
            case 6:
                y5e y5eVar = (y5e) wwd.a(parcel, y5e.CREATOR);
                throw n4c.m(parcel);
            case 7:
                wwd.b(parcel);
                T((yse) wwd.a(parcel, yse.CREATOR));
                break;
            case 8:
                cce cceVar = (cce) wwd.a(parcel, cce.CREATOR);
                throw n4c.m(parcel);
            case 9:
                lce lceVar = (lce) wwd.a(parcel, lce.CREATOR);
                throw n4c.m(parcel);
            case 10:
                abe abeVar = (abe) wwd.a(parcel, abe.CREATOR);
                throw n4c.m(parcel);
            case 11:
                Status status = (Status) wwd.a(parcel, Status.CREATOR);
                wwd.b(parcel);
                U();
                break;
            case 12:
                qte qteVar = (qte) wwd.a(parcel, qte.CREATOR);
                throw n4c.m(parcel);
            case 13:
                pae paeVar = (pae) wwd.a(parcel, pae.CREATOR);
                throw n4c.m(parcel);
            case 14:
                gpe gpeVar = (gpe) wwd.a(parcel, gpe.CREATOR);
                throw n4c.m(parcel);
            case 15:
                xxd xxdVar = (xxd) wwd.a(parcel, xxd.CREATOR);
                throw n4c.m(parcel);
            case 16:
                xxd xxdVar2 = (xxd) wwd.a(parcel, xxd.CREATOR);
                throw n4c.m(parcel);
            case 17:
                g7e g7eVar = (g7e) wwd.a(parcel, g7e.CREATOR);
                throw n4c.m(parcel);
            case 18:
                s7e s7eVar = (s7e) wwd.a(parcel, s7e.CREATOR);
                throw n4c.m(parcel);
            case 19:
                nvd nvdVar = (nvd) wwd.a(parcel, nvd.CREATOR);
                throw n4c.m(parcel);
            case 20:
                xvd xvdVar = (xvd) wwd.a(parcel, xvd.CREATOR);
                throw n4c.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                u6e u6eVar = (u6e) wwd.a(parcel, u6e.CREATOR);
                throw n4c.m(parcel);
            case 23:
                j6e j6eVar = (j6e) wwd.a(parcel, j6e.CREATOR);
                throw n4c.m(parcel);
            case 26:
                oee oeeVar = (oee) wwd.a(parcel, oee.CREATOR);
                throw n4c.m(parcel);
            case 27:
                ore oreVar = (ore) wwd.a(parcel, ore.CREATOR);
                throw n4c.m(parcel);
            case 28:
                e8e e8eVar = (e8e) wwd.a(parcel, e8e.CREATOR);
                throw n4c.m(parcel);
            case 29:
                n9e n9eVar = (n9e) wwd.a(parcel, n9e.CREATOR);
                throw n4c.m(parcel);
            case 30:
                p8e p8eVar = (p8e) wwd.a(parcel, p8e.CREATOR);
                throw n4c.m(parcel);
            case 34:
                mse mseVar = (mse) wwd.a(parcel, mse.CREATOR);
                throw n4c.m(parcel);
            case 35:
                sbe sbeVar = (sbe) wwd.a(parcel, sbe.CREATOR);
                throw n4c.m(parcel);
            case 36:
                eqe eqeVar = (eqe) wwd.a(parcel, eqe.CREATOR);
                throw n4c.m(parcel);
            case 37:
                t9e t9eVar = (t9e) wwd.a(parcel, t9e.CREATOR);
                throw n4c.m(parcel);
            case 38:
                nyd nydVar = (nyd) wwd.a(parcel, nyd.CREATOR);
                throw n4c.m(parcel);
            case 39:
                vce vceVar = (vce) wwd.a(parcel, vce.CREATOR);
                throw n4c.m(parcel);
            case 40:
                apf apfVar = (apf) wwd.a(parcel, apf.CREATOR);
                throw n4c.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
