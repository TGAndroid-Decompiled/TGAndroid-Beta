package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class hgd extends mad implements IInterface {
    public hgd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(moe moeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                u5e u5eVar = (u5e) lsd.a(parcel, u5e.CREATOR);
                throw utb.m(parcel);
            case 3:
                eme emeVar = (eme) lsd.a(parcel, eme.CREATOR);
                throw utb.m(parcel);
            case 4:
                x6e x6eVar = (x6e) lsd.a(parcel, x6e.CREATOR);
                throw utb.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) lsd.a(parcel, DataHolder.CREATOR);
                throw utb.m(parcel);
            case 6:
                m1e m1eVar = (m1e) lsd.a(parcel, m1e.CREATOR);
                throw utb.m(parcel);
            case 7:
                lsd.b(parcel);
                T((moe) lsd.a(parcel, moe.CREATOR));
                break;
            case 8:
                q7e q7eVar = (q7e) lsd.a(parcel, q7e.CREATOR);
                throw utb.m(parcel);
            case 9:
                z7e z7eVar = (z7e) lsd.a(parcel, z7e.CREATOR);
                throw utb.m(parcel);
            case 10:
                o6e o6eVar = (o6e) lsd.a(parcel, o6e.CREATOR);
                throw utb.m(parcel);
            case 11:
                Status status = (Status) lsd.a(parcel, Status.CREATOR);
                lsd.b(parcel);
                U();
                break;
            case 12:
                epe epeVar = (epe) lsd.a(parcel, epe.CREATOR);
                throw utb.m(parcel);
            case 13:
                d6e d6eVar = (d6e) lsd.a(parcel, d6e.CREATOR);
                throw utb.m(parcel);
            case 14:
                uke ukeVar = (uke) lsd.a(parcel, uke.CREATOR);
                throw utb.m(parcel);
            case 15:
                mtd mtdVar = (mtd) lsd.a(parcel, mtd.CREATOR);
                throw utb.m(parcel);
            case 16:
                mtd mtdVar2 = (mtd) lsd.a(parcel, mtd.CREATOR);
                throw utb.m(parcel);
            case 17:
                u2e u2eVar = (u2e) lsd.a(parcel, u2e.CREATOR);
                throw utb.m(parcel);
            case 18:
                g3e g3eVar = (g3e) lsd.a(parcel, g3e.CREATOR);
                throw utb.m(parcel);
            case 19:
                crd crdVar = (crd) lsd.a(parcel, crd.CREATOR);
                throw utb.m(parcel);
            case 20:
                mrd mrdVar = (mrd) lsd.a(parcel, mrd.CREATOR);
                throw utb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                i2e i2eVar = (i2e) lsd.a(parcel, i2e.CREATOR);
                throw utb.m(parcel);
            case 23:
                x1e x1eVar = (x1e) lsd.a(parcel, x1e.CREATOR);
                throw utb.m(parcel);
            case 26:
                cae caeVar = (cae) lsd.a(parcel, cae.CREATOR);
                throw utb.m(parcel);
            case 27:
                cne cneVar = (cne) lsd.a(parcel, cne.CREATOR);
                throw utb.m(parcel);
            case 28:
                s3e s3eVar = (s3e) lsd.a(parcel, s3e.CREATOR);
                throw utb.m(parcel);
            case 29:
                b5e b5eVar = (b5e) lsd.a(parcel, b5e.CREATOR);
                throw utb.m(parcel);
            case 30:
                d4e d4eVar = (d4e) lsd.a(parcel, d4e.CREATOR);
                throw utb.m(parcel);
            case 34:
                aoe aoeVar = (aoe) lsd.a(parcel, aoe.CREATOR);
                throw utb.m(parcel);
            case 35:
                g7e g7eVar = (g7e) lsd.a(parcel, g7e.CREATOR);
                throw utb.m(parcel);
            case 36:
                sle sleVar = (sle) lsd.a(parcel, sle.CREATOR);
                throw utb.m(parcel);
            case 37:
                h5e h5eVar = (h5e) lsd.a(parcel, h5e.CREATOR);
                throw utb.m(parcel);
            case 38:
                bud budVar = (bud) lsd.a(parcel, bud.CREATOR);
                throw utb.m(parcel);
            case 39:
                j8e j8eVar = (j8e) lsd.a(parcel, j8e.CREATOR);
                throw utb.m(parcel);
            case 40:
                pkf pkfVar = (pkf) lsd.a(parcel, pkf.CREATOR);
                throw utb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
