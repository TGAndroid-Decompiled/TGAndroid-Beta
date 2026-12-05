package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class vhd extends acd implements IInterface {
    public vhd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(bqe bqeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                j7e j7eVar = (j7e) aud.a(parcel, j7e.CREATOR);
                throw wub.n(parcel);
            case 3:
                sne sneVar = (sne) aud.a(parcel, sne.CREATOR);
                throw wub.n(parcel);
            case 4:
                m8e m8eVar = (m8e) aud.a(parcel, m8e.CREATOR);
                throw wub.n(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) aud.a(parcel, DataHolder.CREATOR);
                throw wub.n(parcel);
            case 6:
                b3e b3eVar = (b3e) aud.a(parcel, b3e.CREATOR);
                throw wub.n(parcel);
            case 7:
                aud.b(parcel);
                T((bqe) aud.a(parcel, bqe.CREATOR));
                break;
            case 8:
                f9e f9eVar = (f9e) aud.a(parcel, f9e.CREATOR);
                throw wub.n(parcel);
            case 9:
                o9e o9eVar = (o9e) aud.a(parcel, o9e.CREATOR);
                throw wub.n(parcel);
            case 10:
                d8e d8eVar = (d8e) aud.a(parcel, d8e.CREATOR);
                throw wub.n(parcel);
            case 11:
                Status status = (Status) aud.a(parcel, Status.CREATOR);
                aud.b(parcel);
                U();
                break;
            case 12:
                tqe tqeVar = (tqe) aud.a(parcel, tqe.CREATOR);
                throw wub.n(parcel);
            case 13:
                s7e s7eVar = (s7e) aud.a(parcel, s7e.CREATOR);
                throw wub.n(parcel);
            case 14:
                ime imeVar = (ime) aud.a(parcel, ime.CREATOR);
                throw wub.n(parcel);
            case 15:
                bvd bvdVar = (bvd) aud.a(parcel, bvd.CREATOR);
                throw wub.n(parcel);
            case 16:
                bvd bvdVar2 = (bvd) aud.a(parcel, bvd.CREATOR);
                throw wub.n(parcel);
            case 17:
                j4e j4eVar = (j4e) aud.a(parcel, j4e.CREATOR);
                throw wub.n(parcel);
            case 18:
                v4e v4eVar = (v4e) aud.a(parcel, v4e.CREATOR);
                throw wub.n(parcel);
            case 19:
                rsd rsdVar = (rsd) aud.a(parcel, rsd.CREATOR);
                throw wub.n(parcel);
            case 20:
                btd btdVar = (btd) aud.a(parcel, btd.CREATOR);
                throw wub.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                x3e x3eVar = (x3e) aud.a(parcel, x3e.CREATOR);
                throw wub.n(parcel);
            case 23:
                m3e m3eVar = (m3e) aud.a(parcel, m3e.CREATOR);
                throw wub.n(parcel);
            case 26:
                rbe rbeVar = (rbe) aud.a(parcel, rbe.CREATOR);
                throw wub.n(parcel);
            case 27:
                qoe qoeVar = (qoe) aud.a(parcel, qoe.CREATOR);
                throw wub.n(parcel);
            case 28:
                h5e h5eVar = (h5e) aud.a(parcel, h5e.CREATOR);
                throw wub.n(parcel);
            case 29:
                q6e q6eVar = (q6e) aud.a(parcel, q6e.CREATOR);
                throw wub.n(parcel);
            case 30:
                s5e s5eVar = (s5e) aud.a(parcel, s5e.CREATOR);
                throw wub.n(parcel);
            case 34:
                ppe ppeVar = (ppe) aud.a(parcel, ppe.CREATOR);
                throw wub.n(parcel);
            case 35:
                v8e v8eVar = (v8e) aud.a(parcel, v8e.CREATOR);
                throw wub.n(parcel);
            case 36:
                gne gneVar = (gne) aud.a(parcel, gne.CREATOR);
                throw wub.n(parcel);
            case 37:
                w6e w6eVar = (w6e) aud.a(parcel, w6e.CREATOR);
                throw wub.n(parcel);
            case 38:
                qvd qvdVar = (qvd) aud.a(parcel, qvd.CREATOR);
                throw wub.n(parcel);
            case 39:
                y9e y9eVar = (y9e) aud.a(parcel, y9e.CREATOR);
                throw wub.n(parcel);
            case 40:
                dmf dmfVar = (dmf) aud.a(parcel, dmf.CREATOR);
                throw wub.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
