package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class bod extends hid implements IInterface {
    public bod() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(gwe gweVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                ode odeVar = (ode) h0e.a(parcel, ode.CREATOR);
                throw m0c.m(parcel);
            case 3:
                yte yteVar = (yte) h0e.a(parcel, yte.CREATOR);
                throw m0c.m(parcel);
            case 4:
                ree reeVar = (ree) h0e.a(parcel, ree.CREATOR);
                throw m0c.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) h0e.a(parcel, DataHolder.CREATOR);
                throw m0c.m(parcel);
            case 6:
                g9e g9eVar = (g9e) h0e.a(parcel, g9e.CREATOR);
                throw m0c.m(parcel);
            case 7:
                h0e.b(parcel);
                T((gwe) h0e.a(parcel, gwe.CREATOR));
                break;
            case 8:
                kfe kfeVar = (kfe) h0e.a(parcel, kfe.CREATOR);
                throw m0c.m(parcel);
            case 9:
                tfe tfeVar = (tfe) h0e.a(parcel, tfe.CREATOR);
                throw m0c.m(parcel);
            case 10:
                iee ieeVar = (iee) h0e.a(parcel, iee.CREATOR);
                throw m0c.m(parcel);
            case 11:
                Status status = (Status) h0e.a(parcel, Status.CREATOR);
                h0e.b(parcel);
                U();
                break;
            case 12:
                ywe yweVar = (ywe) h0e.a(parcel, ywe.CREATOR);
                throw m0c.m(parcel);
            case 13:
                xde xdeVar = (xde) h0e.a(parcel, xde.CREATOR);
                throw m0c.m(parcel);
            case 14:
                ose oseVar = (ose) h0e.a(parcel, ose.CREATOR);
                throw m0c.m(parcel);
            case 15:
                i1e i1eVar = (i1e) h0e.a(parcel, i1e.CREATOR);
                throw m0c.m(parcel);
            case 16:
                i1e i1eVar2 = (i1e) h0e.a(parcel, i1e.CREATOR);
                throw m0c.m(parcel);
            case 17:
                oae oaeVar = (oae) h0e.a(parcel, oae.CREATOR);
                throw m0c.m(parcel);
            case 18:
                abe abeVar = (abe) h0e.a(parcel, abe.CREATOR);
                throw m0c.m(parcel);
            case 19:
                xyd xydVar = (xyd) h0e.a(parcel, xyd.CREATOR);
                throw m0c.m(parcel);
            case 20:
                hzd hzdVar = (hzd) h0e.a(parcel, hzd.CREATOR);
                throw m0c.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                cae caeVar = (cae) h0e.a(parcel, cae.CREATOR);
                throw m0c.m(parcel);
            case 23:
                r9e r9eVar = (r9e) h0e.a(parcel, r9e.CREATOR);
                throw m0c.m(parcel);
            case 26:
                xhe xheVar = (xhe) h0e.a(parcel, xhe.CREATOR);
                throw m0c.m(parcel);
            case 27:
                wue wueVar = (wue) h0e.a(parcel, wue.CREATOR);
                throw m0c.m(parcel);
            case 28:
                mbe mbeVar = (mbe) h0e.a(parcel, mbe.CREATOR);
                throw m0c.m(parcel);
            case 29:
                vce vceVar = (vce) h0e.a(parcel, vce.CREATOR);
                throw m0c.m(parcel);
            case 30:
                xbe xbeVar = (xbe) h0e.a(parcel, xbe.CREATOR);
                throw m0c.m(parcel);
            case 34:
                uve uveVar = (uve) h0e.a(parcel, uve.CREATOR);
                throw m0c.m(parcel);
            case 35:
                afe afeVar = (afe) h0e.a(parcel, afe.CREATOR);
                throw m0c.m(parcel);
            case 36:
                mte mteVar = (mte) h0e.a(parcel, mte.CREATOR);
                throw m0c.m(parcel);
            case 37:
                bde bdeVar = (bde) h0e.a(parcel, bde.CREATOR);
                throw m0c.m(parcel);
            case 38:
                x1e x1eVar = (x1e) h0e.a(parcel, x1e.CREATOR);
                throw m0c.m(parcel);
            case 39:
                ege egeVar = (ege) h0e.a(parcel, ege.CREATOR);
                throw m0c.m(parcel);
            case 40:
                isf isfVar = (isf) h0e.a(parcel, isf.CREATOR);
                throw m0c.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
