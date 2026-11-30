package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class mcd extends r6d implements IInterface {
    public mcd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(ske skeVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                y1e y1eVar = (y1e) pod.a(parcel, y1e.CREATOR);
                throw mqb.m(parcel);
            case 3:
                jie jieVar = (jie) pod.a(parcel, jie.CREATOR);
                throw mqb.m(parcel);
            case 4:
                b3e b3eVar = (b3e) pod.a(parcel, b3e.CREATOR);
                throw mqb.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) pod.a(parcel, DataHolder.CREATOR);
                throw mqb.m(parcel);
            case 6:
                qxd qxdVar = (qxd) pod.a(parcel, qxd.CREATOR);
                throw mqb.m(parcel);
            case 7:
                pod.b(parcel);
                T((ske) pod.a(parcel, ske.CREATOR));
                break;
            case 8:
                u3e u3eVar = (u3e) pod.a(parcel, u3e.CREATOR);
                throw mqb.m(parcel);
            case 9:
                d4e d4eVar = (d4e) pod.a(parcel, d4e.CREATOR);
                throw mqb.m(parcel);
            case 10:
                s2e s2eVar = (s2e) pod.a(parcel, s2e.CREATOR);
                throw mqb.m(parcel);
            case 11:
                Status status = (Status) pod.a(parcel, Status.CREATOR);
                pod.b(parcel);
                U();
                break;
            case 12:
                kle kleVar = (kle) pod.a(parcel, kle.CREATOR);
                throw mqb.m(parcel);
            case 13:
                h2e h2eVar = (h2e) pod.a(parcel, h2e.CREATOR);
                throw mqb.m(parcel);
            case 14:
                zge zgeVar = (zge) pod.a(parcel, zge.CREATOR);
                throw mqb.m(parcel);
            case 15:
                qpd qpdVar = (qpd) pod.a(parcel, qpd.CREATOR);
                throw mqb.m(parcel);
            case 16:
                qpd qpdVar2 = (qpd) pod.a(parcel, qpd.CREATOR);
                throw mqb.m(parcel);
            case 17:
                yyd yydVar = (yyd) pod.a(parcel, yyd.CREATOR);
                throw mqb.m(parcel);
            case 18:
                jzd jzdVar = (jzd) pod.a(parcel, jzd.CREATOR);
                throw mqb.m(parcel);
            case 19:
                gnd gndVar = (gnd) pod.a(parcel, gnd.CREATOR);
                throw mqb.m(parcel);
            case 20:
                qnd qndVar = (qnd) pod.a(parcel, qnd.CREATOR);
                throw mqb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                myd mydVar = (myd) pod.a(parcel, myd.CREATOR);
                throw mqb.m(parcel);
            case 23:
                byd bydVar = (byd) pod.a(parcel, byd.CREATOR);
                throw mqb.m(parcel);
            case 26:
                g6e g6eVar = (g6e) pod.a(parcel, g6e.CREATOR);
                throw mqb.m(parcel);
            case 27:
                hje hjeVar = (hje) pod.a(parcel, hje.CREATOR);
                throw mqb.m(parcel);
            case 28:
                wzd wzdVar = (wzd) pod.a(parcel, wzd.CREATOR);
                throw mqb.m(parcel);
            case 29:
                f1e f1eVar = (f1e) pod.a(parcel, f1e.CREATOR);
                throw mqb.m(parcel);
            case 30:
                h0e h0eVar = (h0e) pod.a(parcel, h0e.CREATOR);
                throw mqb.m(parcel);
            case 34:
                gke gkeVar = (gke) pod.a(parcel, gke.CREATOR);
                throw mqb.m(parcel);
            case 35:
                k3e k3eVar = (k3e) pod.a(parcel, k3e.CREATOR);
                throw mqb.m(parcel);
            case 36:
                xhe xheVar = (xhe) pod.a(parcel, xhe.CREATOR);
                throw mqb.m(parcel);
            case 37:
                l1e l1eVar = (l1e) pod.a(parcel, l1e.CREATOR);
                throw mqb.m(parcel);
            case 38:
                fqd fqdVar = (fqd) pod.a(parcel, fqd.CREATOR);
                throw mqb.m(parcel);
            case 39:
                n4e n4eVar = (n4e) pod.a(parcel, n4e.CREATOR);
                throw mqb.m(parcel);
            case 40:
                ugf ugfVar = (ugf) pod.a(parcel, ugf.CREATOR);
                throw mqb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
