package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class mwd extends oqd implements IInterface {
    public mwd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(j4f j4fVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                sle sleVar = (sle) j8e.a(parcel, sle.CREATOR);
                throw bxb.n(parcel);
            case 3:
                b2f b2fVar = (b2f) j8e.a(parcel, b2f.CREATOR);
                throw bxb.n(parcel);
            case 4:
                vme vmeVar = (vme) j8e.a(parcel, vme.CREATOR);
                throw bxb.n(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) j8e.a(parcel, DataHolder.CREATOR);
                throw bxb.n(parcel);
            case 6:
                khe kheVar = (khe) j8e.a(parcel, khe.CREATOR);
                throw bxb.n(parcel);
            case 7:
                j8e.b(parcel);
                T((j4f) j8e.a(parcel, j4f.CREATOR));
                break;
            case 8:
                one oneVar = (one) j8e.a(parcel, one.CREATOR);
                throw bxb.n(parcel);
            case 9:
                xne xneVar = (xne) j8e.a(parcel, xne.CREATOR);
                throw bxb.n(parcel);
            case 10:
                mme mmeVar = (mme) j8e.a(parcel, mme.CREATOR);
                throw bxb.n(parcel);
            case 11:
                Status status = (Status) j8e.a(parcel, Status.CREATOR);
                j8e.b(parcel);
                U();
                break;
            case 12:
                b5f b5fVar = (b5f) j8e.a(parcel, b5f.CREATOR);
                throw bxb.n(parcel);
            case 13:
                bme bmeVar = (bme) j8e.a(parcel, bme.CREATOR);
                throw bxb.n(parcel);
            case 14:
                r0f r0fVar = (r0f) j8e.a(parcel, r0f.CREATOR);
                throw bxb.n(parcel);
            case 15:
                k9e k9eVar = (k9e) j8e.a(parcel, k9e.CREATOR);
                throw bxb.n(parcel);
            case 16:
                k9e k9eVar2 = (k9e) j8e.a(parcel, k9e.CREATOR);
                throw bxb.n(parcel);
            case 17:
                sie sieVar = (sie) j8e.a(parcel, sie.CREATOR);
                throw bxb.n(parcel);
            case 18:
                eje ejeVar = (eje) j8e.a(parcel, eje.CREATOR);
                throw bxb.n(parcel);
            case 19:
                a7e a7eVar = (a7e) j8e.a(parcel, a7e.CREATOR);
                throw bxb.n(parcel);
            case 20:
                k7e k7eVar = (k7e) j8e.a(parcel, k7e.CREATOR);
                throw bxb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                gie gieVar = (gie) j8e.a(parcel, gie.CREATOR);
                throw bxb.n(parcel);
            case 23:
                vhe vheVar = (vhe) j8e.a(parcel, vhe.CREATOR);
                throw bxb.n(parcel);
            case 26:
                aqe aqeVar = (aqe) j8e.a(parcel, aqe.CREATOR);
                throw bxb.n(parcel);
            case 27:
                z2f z2fVar = (z2f) j8e.a(parcel, z2f.CREATOR);
                throw bxb.n(parcel);
            case 28:
                rje rjeVar = (rje) j8e.a(parcel, rje.CREATOR);
                throw bxb.n(parcel);
            case 29:
                ale aleVar = (ale) j8e.a(parcel, ale.CREATOR);
                throw bxb.n(parcel);
            case 30:
                cke ckeVar = (cke) j8e.a(parcel, cke.CREATOR);
                throw bxb.n(parcel);
            case 34:
                x3f x3fVar = (x3f) j8e.a(parcel, x3f.CREATOR);
                throw bxb.n(parcel);
            case 35:
                ene eneVar = (ene) j8e.a(parcel, ene.CREATOR);
                throw bxb.n(parcel);
            case 36:
                p1f p1fVar = (p1f) j8e.a(parcel, p1f.CREATOR);
                throw bxb.n(parcel);
            case 37:
                gle gleVar = (gle) j8e.a(parcel, gle.CREATOR);
                throw bxb.n(parcel);
            case 38:
                aae aaeVar = (aae) j8e.a(parcel, aae.CREATOR);
                throw bxb.n(parcel);
            case 39:
                hoe hoeVar = (hoe) j8e.a(parcel, hoe.CREATOR);
                throw bxb.n(parcel);
            case 40:
                k0g k0gVar = (k0g) j8e.a(parcel, k0g.CREATOR);
                throw bxb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
