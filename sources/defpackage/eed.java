package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class eed extends j8d implements IInterface {
    public eed() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(kme kmeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                r3e r3eVar = (r3e) hqd.a(parcel, r3e.CREATOR);
                throw irb.n(parcel);
            case 3:
                cke ckeVar = (cke) hqd.a(parcel, cke.CREATOR);
                throw irb.n(parcel);
            case 4:
                u4e u4eVar = (u4e) hqd.a(parcel, u4e.CREATOR);
                throw irb.n(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) hqd.a(parcel, DataHolder.CREATOR);
                throw irb.n(parcel);
            case 6:
                jzd jzdVar = (jzd) hqd.a(parcel, jzd.CREATOR);
                throw irb.n(parcel);
            case 7:
                hqd.b(parcel);
                T((kme) hqd.a(parcel, kme.CREATOR));
                break;
            case 8:
                n5e n5eVar = (n5e) hqd.a(parcel, n5e.CREATOR);
                throw irb.n(parcel);
            case 9:
                w5e w5eVar = (w5e) hqd.a(parcel, w5e.CREATOR);
                throw irb.n(parcel);
            case 10:
                l4e l4eVar = (l4e) hqd.a(parcel, l4e.CREATOR);
                throw irb.n(parcel);
            case 11:
                Status status = (Status) hqd.a(parcel, Status.CREATOR);
                hqd.b(parcel);
                U();
                break;
            case 12:
                cne cneVar = (cne) hqd.a(parcel, cne.CREATOR);
                throw irb.n(parcel);
            case 13:
                a4e a4eVar = (a4e) hqd.a(parcel, a4e.CREATOR);
                throw irb.n(parcel);
            case 14:
                sie sieVar = (sie) hqd.a(parcel, sie.CREATOR);
                throw irb.n(parcel);
            case 15:
                ird irdVar = (ird) hqd.a(parcel, ird.CREATOR);
                throw irb.n(parcel);
            case 16:
                ird irdVar2 = (ird) hqd.a(parcel, ird.CREATOR);
                throw irb.n(parcel);
            case 17:
                r0e r0eVar = (r0e) hqd.a(parcel, r0e.CREATOR);
                throw irb.n(parcel);
            case 18:
                d1e d1eVar = (d1e) hqd.a(parcel, d1e.CREATOR);
                throw irb.n(parcel);
            case 19:
                yod yodVar = (yod) hqd.a(parcel, yod.CREATOR);
                throw irb.n(parcel);
            case 20:
                ipd ipdVar = (ipd) hqd.a(parcel, ipd.CREATOR);
                throw irb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                f0e f0eVar = (f0e) hqd.a(parcel, f0e.CREATOR);
                throw irb.n(parcel);
            case 23:
                uzd uzdVar = (uzd) hqd.a(parcel, uzd.CREATOR);
                throw irb.n(parcel);
            case 26:
                z7e z7eVar = (z7e) hqd.a(parcel, z7e.CREATOR);
                throw irb.n(parcel);
            case 27:
                ale aleVar = (ale) hqd.a(parcel, ale.CREATOR);
                throw irb.n(parcel);
            case 28:
                p1e p1eVar = (p1e) hqd.a(parcel, p1e.CREATOR);
                throw irb.n(parcel);
            case 29:
                y2e y2eVar = (y2e) hqd.a(parcel, y2e.CREATOR);
                throw irb.n(parcel);
            case 30:
                a2e a2eVar = (a2e) hqd.a(parcel, a2e.CREATOR);
                throw irb.n(parcel);
            case 34:
                yle yleVar = (yle) hqd.a(parcel, yle.CREATOR);
                throw irb.n(parcel);
            case 35:
                d5e d5eVar = (d5e) hqd.a(parcel, d5e.CREATOR);
                throw irb.n(parcel);
            case 36:
                qje qjeVar = (qje) hqd.a(parcel, qje.CREATOR);
                throw irb.n(parcel);
            case 37:
                e3e e3eVar = (e3e) hqd.a(parcel, e3e.CREATOR);
                throw irb.n(parcel);
            case 38:
                xrd xrdVar = (xrd) hqd.a(parcel, xrd.CREATOR);
                throw irb.n(parcel);
            case 39:
                g6e g6eVar = (g6e) hqd.a(parcel, g6e.CREATOR);
                throw irb.n(parcel);
            case 40:
                mif mifVar = (mif) hqd.a(parcel, mif.CREATOR);
                throw irb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
