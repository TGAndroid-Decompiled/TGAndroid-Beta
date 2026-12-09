package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class uid extends zcd implements IInterface {
    public uid() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(zqe zqeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                h8e h8eVar = (h8e) xud.a(parcel, h8e.CREATOR);
                throw kwb.m(parcel);
            case 3:
                roe roeVar = (roe) xud.a(parcel, roe.CREATOR);
                throw kwb.m(parcel);
            case 4:
                k9e k9eVar = (k9e) xud.a(parcel, k9e.CREATOR);
                throw kwb.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) xud.a(parcel, DataHolder.CREATOR);
                throw kwb.m(parcel);
            case 6:
                z3e z3eVar = (z3e) xud.a(parcel, z3e.CREATOR);
                throw kwb.m(parcel);
            case 7:
                xud.b(parcel);
                T((zqe) xud.a(parcel, zqe.CREATOR));
                break;
            case 8:
                dae daeVar = (dae) xud.a(parcel, dae.CREATOR);
                throw kwb.m(parcel);
            case 9:
                mae maeVar = (mae) xud.a(parcel, mae.CREATOR);
                throw kwb.m(parcel);
            case 10:
                b9e b9eVar = (b9e) xud.a(parcel, b9e.CREATOR);
                throw kwb.m(parcel);
            case 11:
                Status status = (Status) xud.a(parcel, Status.CREATOR);
                xud.b(parcel);
                U();
                break;
            case 12:
                rre rreVar = (rre) xud.a(parcel, rre.CREATOR);
                throw kwb.m(parcel);
            case 13:
                q8e q8eVar = (q8e) xud.a(parcel, q8e.CREATOR);
                throw kwb.m(parcel);
            case 14:
                hne hneVar = (hne) xud.a(parcel, hne.CREATOR);
                throw kwb.m(parcel);
            case 15:
                yvd yvdVar = (yvd) xud.a(parcel, yvd.CREATOR);
                throw kwb.m(parcel);
            case 16:
                yvd yvdVar2 = (yvd) xud.a(parcel, yvd.CREATOR);
                throw kwb.m(parcel);
            case 17:
                h5e h5eVar = (h5e) xud.a(parcel, h5e.CREATOR);
                throw kwb.m(parcel);
            case 18:
                t5e t5eVar = (t5e) xud.a(parcel, t5e.CREATOR);
                throw kwb.m(parcel);
            case 19:
                otd otdVar = (otd) xud.a(parcel, otd.CREATOR);
                throw kwb.m(parcel);
            case 20:
                ytd ytdVar = (ytd) xud.a(parcel, ytd.CREATOR);
                throw kwb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                v4e v4eVar = (v4e) xud.a(parcel, v4e.CREATOR);
                throw kwb.m(parcel);
            case 23:
                k4e k4eVar = (k4e) xud.a(parcel, k4e.CREATOR);
                throw kwb.m(parcel);
            case 26:
                pce pceVar = (pce) xud.a(parcel, pce.CREATOR);
                throw kwb.m(parcel);
            case 27:
                ppe ppeVar = (ppe) xud.a(parcel, ppe.CREATOR);
                throw kwb.m(parcel);
            case 28:
                f6e f6eVar = (f6e) xud.a(parcel, f6e.CREATOR);
                throw kwb.m(parcel);
            case 29:
                o7e o7eVar = (o7e) xud.a(parcel, o7e.CREATOR);
                throw kwb.m(parcel);
            case 30:
                q6e q6eVar = (q6e) xud.a(parcel, q6e.CREATOR);
                throw kwb.m(parcel);
            case 34:
                nqe nqeVar = (nqe) xud.a(parcel, nqe.CREATOR);
                throw kwb.m(parcel);
            case 35:
                t9e t9eVar = (t9e) xud.a(parcel, t9e.CREATOR);
                throw kwb.m(parcel);
            case 36:
                foe foeVar = (foe) xud.a(parcel, foe.CREATOR);
                throw kwb.m(parcel);
            case 37:
                u7e u7eVar = (u7e) xud.a(parcel, u7e.CREATOR);
                throw kwb.m(parcel);
            case 38:
                owd owdVar = (owd) xud.a(parcel, owd.CREATOR);
                throw kwb.m(parcel);
            case 39:
                wae waeVar = (wae) xud.a(parcel, wae.CREATOR);
                throw kwb.m(parcel);
            case 40:
                cnf cnfVar = (cnf) xud.a(parcel, cnf.CREATOR);
                throw kwb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
