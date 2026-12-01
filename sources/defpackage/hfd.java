package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class hfd extends m9d implements IInterface {
    public hfd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(mne mneVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                u4e u4eVar = (u4e) krd.a(parcel, u4e.CREATOR);
                throw nsb.n(parcel);
            case 3:
                ele eleVar = (ele) krd.a(parcel, ele.CREATOR);
                throw nsb.n(parcel);
            case 4:
                x5e x5eVar = (x5e) krd.a(parcel, x5e.CREATOR);
                throw nsb.n(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) krd.a(parcel, DataHolder.CREATOR);
                throw nsb.n(parcel);
            case 6:
                l0e l0eVar = (l0e) krd.a(parcel, l0e.CREATOR);
                throw nsb.n(parcel);
            case 7:
                krd.b(parcel);
                T((mne) krd.a(parcel, mne.CREATOR));
                break;
            case 8:
                q6e q6eVar = (q6e) krd.a(parcel, q6e.CREATOR);
                throw nsb.n(parcel);
            case 9:
                z6e z6eVar = (z6e) krd.a(parcel, z6e.CREATOR);
                throw nsb.n(parcel);
            case 10:
                o5e o5eVar = (o5e) krd.a(parcel, o5e.CREATOR);
                throw nsb.n(parcel);
            case 11:
                Status status = (Status) krd.a(parcel, Status.CREATOR);
                krd.b(parcel);
                U();
                break;
            case 12:
                eoe eoeVar = (eoe) krd.a(parcel, eoe.CREATOR);
                throw nsb.n(parcel);
            case 13:
                d5e d5eVar = (d5e) krd.a(parcel, d5e.CREATOR);
                throw nsb.n(parcel);
            case 14:
                uje ujeVar = (uje) krd.a(parcel, uje.CREATOR);
                throw nsb.n(parcel);
            case 15:
                lsd lsdVar = (lsd) krd.a(parcel, lsd.CREATOR);
                throw nsb.n(parcel);
            case 16:
                lsd lsdVar2 = (lsd) krd.a(parcel, lsd.CREATOR);
                throw nsb.n(parcel);
            case 17:
                t1e t1eVar = (t1e) krd.a(parcel, t1e.CREATOR);
                throw nsb.n(parcel);
            case 18:
                f2e f2eVar = (f2e) krd.a(parcel, f2e.CREATOR);
                throw nsb.n(parcel);
            case 19:
                bqd bqdVar = (bqd) krd.a(parcel, bqd.CREATOR);
                throw nsb.n(parcel);
            case 20:
                lqd lqdVar = (lqd) krd.a(parcel, lqd.CREATOR);
                throw nsb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                h1e h1eVar = (h1e) krd.a(parcel, h1e.CREATOR);
                throw nsb.n(parcel);
            case 23:
                w0e w0eVar = (w0e) krd.a(parcel, w0e.CREATOR);
                throw nsb.n(parcel);
            case 26:
                c9e c9eVar = (c9e) krd.a(parcel, c9e.CREATOR);
                throw nsb.n(parcel);
            case 27:
                cme cmeVar = (cme) krd.a(parcel, cme.CREATOR);
                throw nsb.n(parcel);
            case 28:
                r2e r2eVar = (r2e) krd.a(parcel, r2e.CREATOR);
                throw nsb.n(parcel);
            case 29:
                b4e b4eVar = (b4e) krd.a(parcel, b4e.CREATOR);
                throw nsb.n(parcel);
            case 30:
                c3e c3eVar = (c3e) krd.a(parcel, c3e.CREATOR);
                throw nsb.n(parcel);
            case 34:
                ane aneVar = (ane) krd.a(parcel, ane.CREATOR);
                throw nsb.n(parcel);
            case 35:
                g6e g6eVar = (g6e) krd.a(parcel, g6e.CREATOR);
                throw nsb.n(parcel);
            case 36:
                ske skeVar = (ske) krd.a(parcel, ske.CREATOR);
                throw nsb.n(parcel);
            case 37:
                h4e h4eVar = (h4e) krd.a(parcel, h4e.CREATOR);
                throw nsb.n(parcel);
            case 38:
                btd btdVar = (btd) krd.a(parcel, btd.CREATOR);
                throw nsb.n(parcel);
            case 39:
                j7e j7eVar = (j7e) krd.a(parcel, j7e.CREATOR);
                throw nsb.n(parcel);
            case 40:
                ojf ojfVar = (ojf) krd.a(parcel, ojf.CREATOR);
                throw nsb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
