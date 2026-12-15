package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class gkd extends ked implements IInterface {
    public gkd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(kse kseVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                s9e s9eVar = (s9e) iwd.a(parcel, s9e.CREATOR);
                throw c4c.m(parcel);
            case 3:
                cqe cqeVar = (cqe) iwd.a(parcel, cqe.CREATOR);
                throw c4c.m(parcel);
            case 4:
                vae vaeVar = (vae) iwd.a(parcel, vae.CREATOR);
                throw c4c.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) iwd.a(parcel, DataHolder.CREATOR);
                throw c4c.m(parcel);
            case 6:
                k5e k5eVar = (k5e) iwd.a(parcel, k5e.CREATOR);
                throw c4c.m(parcel);
            case 7:
                iwd.b(parcel);
                T((kse) iwd.a(parcel, kse.CREATOR));
                break;
            case 8:
                obe obeVar = (obe) iwd.a(parcel, obe.CREATOR);
                throw c4c.m(parcel);
            case 9:
                xbe xbeVar = (xbe) iwd.a(parcel, xbe.CREATOR);
                throw c4c.m(parcel);
            case 10:
                mae maeVar = (mae) iwd.a(parcel, mae.CREATOR);
                throw c4c.m(parcel);
            case 11:
                Status status = (Status) iwd.a(parcel, Status.CREATOR);
                iwd.b(parcel);
                U();
                break;
            case 12:
                cte cteVar = (cte) iwd.a(parcel, cte.CREATOR);
                throw c4c.m(parcel);
            case 13:
                bae baeVar = (bae) iwd.a(parcel, bae.CREATOR);
                throw c4c.m(parcel);
            case 14:
                soe soeVar = (soe) iwd.a(parcel, soe.CREATOR);
                throw c4c.m(parcel);
            case 15:
                jxd jxdVar = (jxd) iwd.a(parcel, jxd.CREATOR);
                throw c4c.m(parcel);
            case 16:
                jxd jxdVar2 = (jxd) iwd.a(parcel, jxd.CREATOR);
                throw c4c.m(parcel);
            case 17:
                s6e s6eVar = (s6e) iwd.a(parcel, s6e.CREATOR);
                throw c4c.m(parcel);
            case 18:
                e7e e7eVar = (e7e) iwd.a(parcel, e7e.CREATOR);
                throw c4c.m(parcel);
            case 19:
                zud zudVar = (zud) iwd.a(parcel, zud.CREATOR);
                throw c4c.m(parcel);
            case 20:
                jvd jvdVar = (jvd) iwd.a(parcel, jvd.CREATOR);
                throw c4c.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                g6e g6eVar = (g6e) iwd.a(parcel, g6e.CREATOR);
                throw c4c.m(parcel);
            case 23:
                v5e v5eVar = (v5e) iwd.a(parcel, v5e.CREATOR);
                throw c4c.m(parcel);
            case 26:
                aee aeeVar = (aee) iwd.a(parcel, aee.CREATOR);
                throw c4c.m(parcel);
            case 27:
                are areVar = (are) iwd.a(parcel, are.CREATOR);
                throw c4c.m(parcel);
            case 28:
                q7e q7eVar = (q7e) iwd.a(parcel, q7e.CREATOR);
                throw c4c.m(parcel);
            case 29:
                z8e z8eVar = (z8e) iwd.a(parcel, z8e.CREATOR);
                throw c4c.m(parcel);
            case 30:
                b8e b8eVar = (b8e) iwd.a(parcel, b8e.CREATOR);
                throw c4c.m(parcel);
            case 34:
                yre yreVar = (yre) iwd.a(parcel, yre.CREATOR);
                throw c4c.m(parcel);
            case 35:
                ebe ebeVar = (ebe) iwd.a(parcel, ebe.CREATOR);
                throw c4c.m(parcel);
            case 36:
                qpe qpeVar = (qpe) iwd.a(parcel, qpe.CREATOR);
                throw c4c.m(parcel);
            case 37:
                f9e f9eVar = (f9e) iwd.a(parcel, f9e.CREATOR);
                throw c4c.m(parcel);
            case 38:
                zxd zxdVar = (zxd) iwd.a(parcel, zxd.CREATOR);
                throw c4c.m(parcel);
            case 39:
                hce hceVar = (hce) iwd.a(parcel, hce.CREATOR);
                throw c4c.m(parcel);
            case 40:
                mof mofVar = (mof) iwd.a(parcel, mof.CREATOR);
                throw c4c.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
