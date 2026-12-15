package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class rkd extends ved implements IInterface {
    public rkd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(wse wseVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                eae eaeVar = (eae) uwd.a(parcel, eae.CREATOR);
                throw l4c.m(parcel);
            case 3:
                oqe oqeVar = (oqe) uwd.a(parcel, oqe.CREATOR);
                throw l4c.m(parcel);
            case 4:
                hbe hbeVar = (hbe) uwd.a(parcel, hbe.CREATOR);
                throw l4c.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) uwd.a(parcel, DataHolder.CREATOR);
                throw l4c.m(parcel);
            case 6:
                w5e w5eVar = (w5e) uwd.a(parcel, w5e.CREATOR);
                throw l4c.m(parcel);
            case 7:
                uwd.b(parcel);
                T((wse) uwd.a(parcel, wse.CREATOR));
                break;
            case 8:
                ace aceVar = (ace) uwd.a(parcel, ace.CREATOR);
                throw l4c.m(parcel);
            case 9:
                jce jceVar = (jce) uwd.a(parcel, jce.CREATOR);
                throw l4c.m(parcel);
            case 10:
                yae yaeVar = (yae) uwd.a(parcel, yae.CREATOR);
                throw l4c.m(parcel);
            case 11:
                Status status = (Status) uwd.a(parcel, Status.CREATOR);
                uwd.b(parcel);
                U();
                break;
            case 12:
                ote oteVar = (ote) uwd.a(parcel, ote.CREATOR);
                throw l4c.m(parcel);
            case 13:
                nae naeVar = (nae) uwd.a(parcel, nae.CREATOR);
                throw l4c.m(parcel);
            case 14:
                epe epeVar = (epe) uwd.a(parcel, epe.CREATOR);
                throw l4c.m(parcel);
            case 15:
                vxd vxdVar = (vxd) uwd.a(parcel, vxd.CREATOR);
                throw l4c.m(parcel);
            case 16:
                vxd vxdVar2 = (vxd) uwd.a(parcel, vxd.CREATOR);
                throw l4c.m(parcel);
            case 17:
                e7e e7eVar = (e7e) uwd.a(parcel, e7e.CREATOR);
                throw l4c.m(parcel);
            case 18:
                q7e q7eVar = (q7e) uwd.a(parcel, q7e.CREATOR);
                throw l4c.m(parcel);
            case 19:
                lvd lvdVar = (lvd) uwd.a(parcel, lvd.CREATOR);
                throw l4c.m(parcel);
            case 20:
                vvd vvdVar = (vvd) uwd.a(parcel, vvd.CREATOR);
                throw l4c.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                s6e s6eVar = (s6e) uwd.a(parcel, s6e.CREATOR);
                throw l4c.m(parcel);
            case 23:
                h6e h6eVar = (h6e) uwd.a(parcel, h6e.CREATOR);
                throw l4c.m(parcel);
            case 26:
                mee meeVar = (mee) uwd.a(parcel, mee.CREATOR);
                throw l4c.m(parcel);
            case 27:
                mre mreVar = (mre) uwd.a(parcel, mre.CREATOR);
                throw l4c.m(parcel);
            case 28:
                c8e c8eVar = (c8e) uwd.a(parcel, c8e.CREATOR);
                throw l4c.m(parcel);
            case 29:
                l9e l9eVar = (l9e) uwd.a(parcel, l9e.CREATOR);
                throw l4c.m(parcel);
            case 30:
                n8e n8eVar = (n8e) uwd.a(parcel, n8e.CREATOR);
                throw l4c.m(parcel);
            case 34:
                kse kseVar = (kse) uwd.a(parcel, kse.CREATOR);
                throw l4c.m(parcel);
            case 35:
                qbe qbeVar = (qbe) uwd.a(parcel, qbe.CREATOR);
                throw l4c.m(parcel);
            case 36:
                cqe cqeVar = (cqe) uwd.a(parcel, cqe.CREATOR);
                throw l4c.m(parcel);
            case 37:
                r9e r9eVar = (r9e) uwd.a(parcel, r9e.CREATOR);
                throw l4c.m(parcel);
            case 38:
                lyd lydVar = (lyd) uwd.a(parcel, lyd.CREATOR);
                throw l4c.m(parcel);
            case 39:
                tce tceVar = (tce) uwd.a(parcel, tce.CREATOR);
                throw l4c.m(parcel);
            case 40:
                yof yofVar = (yof) uwd.a(parcel, yof.CREATOR);
                throw l4c.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
