package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class pkd extends ted implements IInterface {
    public pkd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(use useVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                cae caeVar = (cae) swd.a(parcel, cae.CREATOR);
                throw j4c.m(parcel);
            case 3:
                mqe mqeVar = (mqe) swd.a(parcel, mqe.CREATOR);
                throw j4c.m(parcel);
            case 4:
                fbe fbeVar = (fbe) swd.a(parcel, fbe.CREATOR);
                throw j4c.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) swd.a(parcel, DataHolder.CREATOR);
                throw j4c.m(parcel);
            case 6:
                u5e u5eVar = (u5e) swd.a(parcel, u5e.CREATOR);
                throw j4c.m(parcel);
            case 7:
                swd.b(parcel);
                T((use) swd.a(parcel, use.CREATOR));
                break;
            case 8:
                ybe ybeVar = (ybe) swd.a(parcel, ybe.CREATOR);
                throw j4c.m(parcel);
            case 9:
                hce hceVar = (hce) swd.a(parcel, hce.CREATOR);
                throw j4c.m(parcel);
            case 10:
                wae waeVar = (wae) swd.a(parcel, wae.CREATOR);
                throw j4c.m(parcel);
            case 11:
                Status status = (Status) swd.a(parcel, Status.CREATOR);
                swd.b(parcel);
                U();
                break;
            case 12:
                mte mteVar = (mte) swd.a(parcel, mte.CREATOR);
                throw j4c.m(parcel);
            case 13:
                lae laeVar = (lae) swd.a(parcel, lae.CREATOR);
                throw j4c.m(parcel);
            case 14:
                cpe cpeVar = (cpe) swd.a(parcel, cpe.CREATOR);
                throw j4c.m(parcel);
            case 15:
                txd txdVar = (txd) swd.a(parcel, txd.CREATOR);
                throw j4c.m(parcel);
            case 16:
                txd txdVar2 = (txd) swd.a(parcel, txd.CREATOR);
                throw j4c.m(parcel);
            case 17:
                c7e c7eVar = (c7e) swd.a(parcel, c7e.CREATOR);
                throw j4c.m(parcel);
            case 18:
                o7e o7eVar = (o7e) swd.a(parcel, o7e.CREATOR);
                throw j4c.m(parcel);
            case 19:
                jvd jvdVar = (jvd) swd.a(parcel, jvd.CREATOR);
                throw j4c.m(parcel);
            case 20:
                tvd tvdVar = (tvd) swd.a(parcel, tvd.CREATOR);
                throw j4c.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                q6e q6eVar = (q6e) swd.a(parcel, q6e.CREATOR);
                throw j4c.m(parcel);
            case 23:
                f6e f6eVar = (f6e) swd.a(parcel, f6e.CREATOR);
                throw j4c.m(parcel);
            case 26:
                kee keeVar = (kee) swd.a(parcel, kee.CREATOR);
                throw j4c.m(parcel);
            case 27:
                kre kreVar = (kre) swd.a(parcel, kre.CREATOR);
                throw j4c.m(parcel);
            case 28:
                a8e a8eVar = (a8e) swd.a(parcel, a8e.CREATOR);
                throw j4c.m(parcel);
            case 29:
                j9e j9eVar = (j9e) swd.a(parcel, j9e.CREATOR);
                throw j4c.m(parcel);
            case 30:
                l8e l8eVar = (l8e) swd.a(parcel, l8e.CREATOR);
                throw j4c.m(parcel);
            case 34:
                ise iseVar = (ise) swd.a(parcel, ise.CREATOR);
                throw j4c.m(parcel);
            case 35:
                obe obeVar = (obe) swd.a(parcel, obe.CREATOR);
                throw j4c.m(parcel);
            case 36:
                aqe aqeVar = (aqe) swd.a(parcel, aqe.CREATOR);
                throw j4c.m(parcel);
            case 37:
                p9e p9eVar = (p9e) swd.a(parcel, p9e.CREATOR);
                throw j4c.m(parcel);
            case 38:
                jyd jydVar = (jyd) swd.a(parcel, jyd.CREATOR);
                throw j4c.m(parcel);
            case 39:
                rce rceVar = (rce) swd.a(parcel, rce.CREATOR);
                throw j4c.m(parcel);
            case 40:
                wof wofVar = (wof) swd.a(parcel, wof.CREATOR);
                throw j4c.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
