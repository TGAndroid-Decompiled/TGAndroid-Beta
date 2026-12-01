package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class efd extends j9d implements IInterface {
    public efd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(jne jneVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                r4e r4eVar = (r4e) hrd.a(parcel, r4e.CREATOR);
                throw ksb.n(parcel);
            case 3:
                ble bleVar = (ble) hrd.a(parcel, ble.CREATOR);
                throw ksb.n(parcel);
            case 4:
                u5e u5eVar = (u5e) hrd.a(parcel, u5e.CREATOR);
                throw ksb.n(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) hrd.a(parcel, DataHolder.CREATOR);
                throw ksb.n(parcel);
            case 6:
                i0e i0eVar = (i0e) hrd.a(parcel, i0e.CREATOR);
                throw ksb.n(parcel);
            case 7:
                hrd.b(parcel);
                T((jne) hrd.a(parcel, jne.CREATOR));
                break;
            case 8:
                n6e n6eVar = (n6e) hrd.a(parcel, n6e.CREATOR);
                throw ksb.n(parcel);
            case 9:
                w6e w6eVar = (w6e) hrd.a(parcel, w6e.CREATOR);
                throw ksb.n(parcel);
            case 10:
                l5e l5eVar = (l5e) hrd.a(parcel, l5e.CREATOR);
                throw ksb.n(parcel);
            case 11:
                Status status = (Status) hrd.a(parcel, Status.CREATOR);
                hrd.b(parcel);
                U();
                break;
            case 12:
                boe boeVar = (boe) hrd.a(parcel, boe.CREATOR);
                throw ksb.n(parcel);
            case 13:
                a5e a5eVar = (a5e) hrd.a(parcel, a5e.CREATOR);
                throw ksb.n(parcel);
            case 14:
                rje rjeVar = (rje) hrd.a(parcel, rje.CREATOR);
                throw ksb.n(parcel);
            case 15:
                isd isdVar = (isd) hrd.a(parcel, isd.CREATOR);
                throw ksb.n(parcel);
            case 16:
                isd isdVar2 = (isd) hrd.a(parcel, isd.CREATOR);
                throw ksb.n(parcel);
            case 17:
                q1e q1eVar = (q1e) hrd.a(parcel, q1e.CREATOR);
                throw ksb.n(parcel);
            case 18:
                c2e c2eVar = (c2e) hrd.a(parcel, c2e.CREATOR);
                throw ksb.n(parcel);
            case 19:
                ypd ypdVar = (ypd) hrd.a(parcel, ypd.CREATOR);
                throw ksb.n(parcel);
            case 20:
                iqd iqdVar = (iqd) hrd.a(parcel, iqd.CREATOR);
                throw ksb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                e1e e1eVar = (e1e) hrd.a(parcel, e1e.CREATOR);
                throw ksb.n(parcel);
            case 23:
                t0e t0eVar = (t0e) hrd.a(parcel, t0e.CREATOR);
                throw ksb.n(parcel);
            case 26:
                z8e z8eVar = (z8e) hrd.a(parcel, z8e.CREATOR);
                throw ksb.n(parcel);
            case 27:
                zle zleVar = (zle) hrd.a(parcel, zle.CREATOR);
                throw ksb.n(parcel);
            case 28:
                o2e o2eVar = (o2e) hrd.a(parcel, o2e.CREATOR);
                throw ksb.n(parcel);
            case 29:
                y3e y3eVar = (y3e) hrd.a(parcel, y3e.CREATOR);
                throw ksb.n(parcel);
            case 30:
                z2e z2eVar = (z2e) hrd.a(parcel, z2e.CREATOR);
                throw ksb.n(parcel);
            case 34:
                xme xmeVar = (xme) hrd.a(parcel, xme.CREATOR);
                throw ksb.n(parcel);
            case 35:
                d6e d6eVar = (d6e) hrd.a(parcel, d6e.CREATOR);
                throw ksb.n(parcel);
            case 36:
                pke pkeVar = (pke) hrd.a(parcel, pke.CREATOR);
                throw ksb.n(parcel);
            case 37:
                e4e e4eVar = (e4e) hrd.a(parcel, e4e.CREATOR);
                throw ksb.n(parcel);
            case 38:
                ysd ysdVar = (ysd) hrd.a(parcel, ysd.CREATOR);
                throw ksb.n(parcel);
            case 39:
                g7e g7eVar = (g7e) hrd.a(parcel, g7e.CREATOR);
                throw ksb.n(parcel);
            case 40:
                ljf ljfVar = (ljf) hrd.a(parcel, ljf.CREATOR);
                throw ksb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
