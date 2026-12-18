package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class hvd extends jpd implements IInterface {
    public hvd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(f3f f3fVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                lke lkeVar = (lke) d7e.a(parcel, lke.CREATOR);
                throw cyb.k(parcel);
            case 3:
                w0f w0fVar = (w0f) d7e.a(parcel, w0f.CREATOR);
                throw cyb.k(parcel);
            case 4:
                ple pleVar = (ple) d7e.a(parcel, ple.CREATOR);
                throw cyb.k(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) d7e.a(parcel, DataHolder.CREATOR);
                throw cyb.k(parcel);
            case 6:
                dge dgeVar = (dge) d7e.a(parcel, dge.CREATOR);
                throw cyb.k(parcel);
            case 7:
                d7e.b(parcel);
                T((f3f) d7e.a(parcel, f3f.CREATOR));
                break;
            case 8:
                ime imeVar = (ime) d7e.a(parcel, ime.CREATOR);
                throw cyb.k(parcel);
            case 9:
                rme rmeVar = (rme) d7e.a(parcel, rme.CREATOR);
                throw cyb.k(parcel);
            case 10:
                gle gleVar = (gle) d7e.a(parcel, gle.CREATOR);
                throw cyb.k(parcel);
            case 11:
                Status status = (Status) d7e.a(parcel, Status.CREATOR);
                d7e.b(parcel);
                U();
                break;
            case 12:
                x3f x3fVar = (x3f) d7e.a(parcel, x3f.CREATOR);
                throw cyb.k(parcel);
            case 13:
                vke vkeVar = (vke) d7e.a(parcel, vke.CREATOR);
                throw cyb.k(parcel);
            case 14:
                mze mzeVar = (mze) d7e.a(parcel, mze.CREATOR);
                throw cyb.k(parcel);
            case 15:
                e8e e8eVar = (e8e) d7e.a(parcel, e8e.CREATOR);
                throw cyb.k(parcel);
            case 16:
                e8e e8eVar2 = (e8e) d7e.a(parcel, e8e.CREATOR);
                throw cyb.k(parcel);
            case 17:
                lhe lheVar = (lhe) d7e.a(parcel, lhe.CREATOR);
                throw cyb.k(parcel);
            case 18:
                xhe xheVar = (xhe) d7e.a(parcel, xhe.CREATOR);
                throw cyb.k(parcel);
            case 19:
                u5e u5eVar = (u5e) d7e.a(parcel, u5e.CREATOR);
                throw cyb.k(parcel);
            case 20:
                e6e e6eVar = (e6e) d7e.a(parcel, e6e.CREATOR);
                throw cyb.k(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                zge zgeVar = (zge) d7e.a(parcel, zge.CREATOR);
                throw cyb.k(parcel);
            case 23:
                oge ogeVar = (oge) d7e.a(parcel, oge.CREATOR);
                throw cyb.k(parcel);
            case 26:
                uoe uoeVar = (uoe) d7e.a(parcel, uoe.CREATOR);
                throw cyb.k(parcel);
            case 27:
                u1f u1fVar = (u1f) d7e.a(parcel, u1f.CREATOR);
                throw cyb.k(parcel);
            case 28:
                kie kieVar = (kie) d7e.a(parcel, kie.CREATOR);
                throw cyb.k(parcel);
            case 29:
                tje tjeVar = (tje) d7e.a(parcel, tje.CREATOR);
                throw cyb.k(parcel);
            case 30:
                vie vieVar = (vie) d7e.a(parcel, vie.CREATOR);
                throw cyb.k(parcel);
            case 34:
                t2f t2fVar = (t2f) d7e.a(parcel, t2f.CREATOR);
                throw cyb.k(parcel);
            case 35:
                yle yleVar = (yle) d7e.a(parcel, yle.CREATOR);
                throw cyb.k(parcel);
            case 36:
                k0f k0fVar = (k0f) d7e.a(parcel, k0f.CREATOR);
                throw cyb.k(parcel);
            case 37:
                zje zjeVar = (zje) d7e.a(parcel, zje.CREATOR);
                throw cyb.k(parcel);
            case 38:
                t8e t8eVar = (t8e) d7e.a(parcel, t8e.CREATOR);
                throw cyb.k(parcel);
            case 39:
                bne bneVar = (bne) d7e.a(parcel, bne.CREATOR);
                throw cyb.k(parcel);
            case 40:
                gzf gzfVar = (gzf) d7e.a(parcel, gzf.CREATOR);
                throw cyb.k(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
