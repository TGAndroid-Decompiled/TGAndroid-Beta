package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class ggd extends lad implements IInterface {
    public ggd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(loe loeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                t5e t5eVar = (t5e) ksd.a(parcel, t5e.CREATOR);
                throw zzb.m(parcel);
            case 3:
                dme dmeVar = (dme) ksd.a(parcel, dme.CREATOR);
                throw zzb.m(parcel);
            case 4:
                w6e w6eVar = (w6e) ksd.a(parcel, w6e.CREATOR);
                throw zzb.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) ksd.a(parcel, DataHolder.CREATOR);
                throw zzb.m(parcel);
            case 6:
                l1e l1eVar = (l1e) ksd.a(parcel, l1e.CREATOR);
                throw zzb.m(parcel);
            case 7:
                ksd.b(parcel);
                T((loe) ksd.a(parcel, loe.CREATOR));
                break;
            case 8:
                p7e p7eVar = (p7e) ksd.a(parcel, p7e.CREATOR);
                throw zzb.m(parcel);
            case 9:
                y7e y7eVar = (y7e) ksd.a(parcel, y7e.CREATOR);
                throw zzb.m(parcel);
            case 10:
                n6e n6eVar = (n6e) ksd.a(parcel, n6e.CREATOR);
                throw zzb.m(parcel);
            case 11:
                Status status = (Status) ksd.a(parcel, Status.CREATOR);
                ksd.b(parcel);
                U();
                break;
            case 12:
                dpe dpeVar = (dpe) ksd.a(parcel, dpe.CREATOR);
                throw zzb.m(parcel);
            case 13:
                c6e c6eVar = (c6e) ksd.a(parcel, c6e.CREATOR);
                throw zzb.m(parcel);
            case 14:
                tke tkeVar = (tke) ksd.a(parcel, tke.CREATOR);
                throw zzb.m(parcel);
            case 15:
                ltd ltdVar = (ltd) ksd.a(parcel, ltd.CREATOR);
                throw zzb.m(parcel);
            case 16:
                ltd ltdVar2 = (ltd) ksd.a(parcel, ltd.CREATOR);
                throw zzb.m(parcel);
            case 17:
                t2e t2eVar = (t2e) ksd.a(parcel, t2e.CREATOR);
                throw zzb.m(parcel);
            case 18:
                f3e f3eVar = (f3e) ksd.a(parcel, f3e.CREATOR);
                throw zzb.m(parcel);
            case 19:
                brd brdVar = (brd) ksd.a(parcel, brd.CREATOR);
                throw zzb.m(parcel);
            case 20:
                lrd lrdVar = (lrd) ksd.a(parcel, lrd.CREATOR);
                throw zzb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                h2e h2eVar = (h2e) ksd.a(parcel, h2e.CREATOR);
                throw zzb.m(parcel);
            case 23:
                w1e w1eVar = (w1e) ksd.a(parcel, w1e.CREATOR);
                throw zzb.m(parcel);
            case 26:
                bae baeVar = (bae) ksd.a(parcel, bae.CREATOR);
                throw zzb.m(parcel);
            case 27:
                bne bneVar = (bne) ksd.a(parcel, bne.CREATOR);
                throw zzb.m(parcel);
            case 28:
                r3e r3eVar = (r3e) ksd.a(parcel, r3e.CREATOR);
                throw zzb.m(parcel);
            case 29:
                a5e a5eVar = (a5e) ksd.a(parcel, a5e.CREATOR);
                throw zzb.m(parcel);
            case 30:
                c4e c4eVar = (c4e) ksd.a(parcel, c4e.CREATOR);
                throw zzb.m(parcel);
            case 34:
                zne zneVar = (zne) ksd.a(parcel, zne.CREATOR);
                throw zzb.m(parcel);
            case 35:
                f7e f7eVar = (f7e) ksd.a(parcel, f7e.CREATOR);
                throw zzb.m(parcel);
            case 36:
                rle rleVar = (rle) ksd.a(parcel, rle.CREATOR);
                throw zzb.m(parcel);
            case 37:
                g5e g5eVar = (g5e) ksd.a(parcel, g5e.CREATOR);
                throw zzb.m(parcel);
            case 38:
                aud audVar = (aud) ksd.a(parcel, aud.CREATOR);
                throw zzb.m(parcel);
            case 39:
                i8e i8eVar = (i8e) ksd.a(parcel, i8e.CREATOR);
                throw zzb.m(parcel);
            case 40:
                okf okfVar = (okf) ksd.a(parcel, okf.CREATOR);
                throw zzb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
