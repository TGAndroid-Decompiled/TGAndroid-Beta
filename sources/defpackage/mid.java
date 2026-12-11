package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class mid extends scd implements IInterface {
    public mid() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(rqe rqeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                a8e a8eVar = (a8e) rud.a(parcel, a8e.CREATOR);
                throw gwb.m(parcel);
            case 3:
                joe joeVar = (joe) rud.a(parcel, joe.CREATOR);
                throw gwb.m(parcel);
            case 4:
                d9e d9eVar = (d9e) rud.a(parcel, d9e.CREATOR);
                throw gwb.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) rud.a(parcel, DataHolder.CREATOR);
                throw gwb.m(parcel);
            case 6:
                s3e s3eVar = (s3e) rud.a(parcel, s3e.CREATOR);
                throw gwb.m(parcel);
            case 7:
                rud.b(parcel);
                T((rqe) rud.a(parcel, rqe.CREATOR));
                break;
            case 8:
                w9e w9eVar = (w9e) rud.a(parcel, w9e.CREATOR);
                throw gwb.m(parcel);
            case 9:
                fae faeVar = (fae) rud.a(parcel, fae.CREATOR);
                throw gwb.m(parcel);
            case 10:
                u8e u8eVar = (u8e) rud.a(parcel, u8e.CREATOR);
                throw gwb.m(parcel);
            case 11:
                Status status = (Status) rud.a(parcel, Status.CREATOR);
                rud.b(parcel);
                U();
                break;
            case 12:
                jre jreVar = (jre) rud.a(parcel, jre.CREATOR);
                throw gwb.m(parcel);
            case 13:
                j8e j8eVar = (j8e) rud.a(parcel, j8e.CREATOR);
                throw gwb.m(parcel);
            case 14:
                zme zmeVar = (zme) rud.a(parcel, zme.CREATOR);
                throw gwb.m(parcel);
            case 15:
                svd svdVar = (svd) rud.a(parcel, svd.CREATOR);
                throw gwb.m(parcel);
            case 16:
                svd svdVar2 = (svd) rud.a(parcel, svd.CREATOR);
                throw gwb.m(parcel);
            case 17:
                a5e a5eVar = (a5e) rud.a(parcel, a5e.CREATOR);
                throw gwb.m(parcel);
            case 18:
                m5e m5eVar = (m5e) rud.a(parcel, m5e.CREATOR);
                throw gwb.m(parcel);
            case 19:
                itd itdVar = (itd) rud.a(parcel, itd.CREATOR);
                throw gwb.m(parcel);
            case 20:
                std stdVar = (std) rud.a(parcel, std.CREATOR);
                throw gwb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                o4e o4eVar = (o4e) rud.a(parcel, o4e.CREATOR);
                throw gwb.m(parcel);
            case 23:
                d4e d4eVar = (d4e) rud.a(parcel, d4e.CREATOR);
                throw gwb.m(parcel);
            case 26:
                ice iceVar = (ice) rud.a(parcel, ice.CREATOR);
                throw gwb.m(parcel);
            case 27:
                hpe hpeVar = (hpe) rud.a(parcel, hpe.CREATOR);
                throw gwb.m(parcel);
            case 28:
                y5e y5eVar = (y5e) rud.a(parcel, y5e.CREATOR);
                throw gwb.m(parcel);
            case 29:
                h7e h7eVar = (h7e) rud.a(parcel, h7e.CREATOR);
                throw gwb.m(parcel);
            case 30:
                j6e j6eVar = (j6e) rud.a(parcel, j6e.CREATOR);
                throw gwb.m(parcel);
            case 34:
                fqe fqeVar = (fqe) rud.a(parcel, fqe.CREATOR);
                throw gwb.m(parcel);
            case 35:
                m9e m9eVar = (m9e) rud.a(parcel, m9e.CREATOR);
                throw gwb.m(parcel);
            case 36:
                xne xneVar = (xne) rud.a(parcel, xne.CREATOR);
                throw gwb.m(parcel);
            case 37:
                n7e n7eVar = (n7e) rud.a(parcel, n7e.CREATOR);
                throw gwb.m(parcel);
            case 38:
                hwd hwdVar = (hwd) rud.a(parcel, hwd.CREATOR);
                throw gwb.m(parcel);
            case 39:
                pae paeVar = (pae) rud.a(parcel, pae.CREATOR);
                throw gwb.m(parcel);
            case 40:
                umf umfVar = (umf) rud.a(parcel, umf.CREATOR);
                throw gwb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
