package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class ifd extends n9d implements IInterface {
    public ifd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(nne nneVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                v4e v4eVar = (v4e) lrd.a(parcel, v4e.CREATOR);
                throw psb.n(parcel);
            case 3:
                fle fleVar = (fle) lrd.a(parcel, fle.CREATOR);
                throw psb.n(parcel);
            case 4:
                y5e y5eVar = (y5e) lrd.a(parcel, y5e.CREATOR);
                throw psb.n(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) lrd.a(parcel, DataHolder.CREATOR);
                throw psb.n(parcel);
            case 6:
                m0e m0eVar = (m0e) lrd.a(parcel, m0e.CREATOR);
                throw psb.n(parcel);
            case 7:
                lrd.b(parcel);
                T((nne) lrd.a(parcel, nne.CREATOR));
                break;
            case 8:
                r6e r6eVar = (r6e) lrd.a(parcel, r6e.CREATOR);
                throw psb.n(parcel);
            case 9:
                a7e a7eVar = (a7e) lrd.a(parcel, a7e.CREATOR);
                throw psb.n(parcel);
            case 10:
                p5e p5eVar = (p5e) lrd.a(parcel, p5e.CREATOR);
                throw psb.n(parcel);
            case 11:
                Status status = (Status) lrd.a(parcel, Status.CREATOR);
                lrd.b(parcel);
                U();
                break;
            case 12:
                foe foeVar = (foe) lrd.a(parcel, foe.CREATOR);
                throw psb.n(parcel);
            case 13:
                e5e e5eVar = (e5e) lrd.a(parcel, e5e.CREATOR);
                throw psb.n(parcel);
            case 14:
                vje vjeVar = (vje) lrd.a(parcel, vje.CREATOR);
                throw psb.n(parcel);
            case 15:
                msd msdVar = (msd) lrd.a(parcel, msd.CREATOR);
                throw psb.n(parcel);
            case 16:
                msd msdVar2 = (msd) lrd.a(parcel, msd.CREATOR);
                throw psb.n(parcel);
            case 17:
                u1e u1eVar = (u1e) lrd.a(parcel, u1e.CREATOR);
                throw psb.n(parcel);
            case 18:
                g2e g2eVar = (g2e) lrd.a(parcel, g2e.CREATOR);
                throw psb.n(parcel);
            case 19:
                cqd cqdVar = (cqd) lrd.a(parcel, cqd.CREATOR);
                throw psb.n(parcel);
            case 20:
                mqd mqdVar = (mqd) lrd.a(parcel, mqd.CREATOR);
                throw psb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                i1e i1eVar = (i1e) lrd.a(parcel, i1e.CREATOR);
                throw psb.n(parcel);
            case 23:
                x0e x0eVar = (x0e) lrd.a(parcel, x0e.CREATOR);
                throw psb.n(parcel);
            case 26:
                d9e d9eVar = (d9e) lrd.a(parcel, d9e.CREATOR);
                throw psb.n(parcel);
            case 27:
                dme dmeVar = (dme) lrd.a(parcel, dme.CREATOR);
                throw psb.n(parcel);
            case 28:
                s2e s2eVar = (s2e) lrd.a(parcel, s2e.CREATOR);
                throw psb.n(parcel);
            case 29:
                c4e c4eVar = (c4e) lrd.a(parcel, c4e.CREATOR);
                throw psb.n(parcel);
            case 30:
                d3e d3eVar = (d3e) lrd.a(parcel, d3e.CREATOR);
                throw psb.n(parcel);
            case 34:
                bne bneVar = (bne) lrd.a(parcel, bne.CREATOR);
                throw psb.n(parcel);
            case 35:
                h6e h6eVar = (h6e) lrd.a(parcel, h6e.CREATOR);
                throw psb.n(parcel);
            case 36:
                tke tkeVar = (tke) lrd.a(parcel, tke.CREATOR);
                throw psb.n(parcel);
            case 37:
                i4e i4eVar = (i4e) lrd.a(parcel, i4e.CREATOR);
                throw psb.n(parcel);
            case 38:
                ctd ctdVar = (ctd) lrd.a(parcel, ctd.CREATOR);
                throw psb.n(parcel);
            case 39:
                k7e k7eVar = (k7e) lrd.a(parcel, k7e.CREATOR);
                throw psb.n(parcel);
            case 40:
                pjf pjfVar = (pjf) lrd.a(parcel, pjf.CREATOR);
                throw psb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
