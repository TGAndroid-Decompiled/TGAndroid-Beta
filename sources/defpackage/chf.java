package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class chf extends dbf implements IInterface {
    public chf() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(yog yogVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                h6g h6gVar = (h6g) zsf.a(parcel, h6g.CREATOR);
                throw ayb.n(parcel);
            case 3:
                qmg qmgVar = (qmg) zsf.a(parcel, qmg.CREATOR);
                throw ayb.n(parcel);
            case 4:
                k7g k7gVar = (k7g) zsf.a(parcel, k7g.CREATOR);
                throw ayb.n(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) zsf.a(parcel, DataHolder.CREATOR);
                throw ayb.n(parcel);
            case 6:
                z1g z1gVar = (z1g) zsf.a(parcel, z1g.CREATOR);
                throw ayb.n(parcel);
            case 7:
                zsf.b(parcel);
                T((yog) zsf.a(parcel, yog.CREATOR));
                break;
            case 8:
                d8g d8gVar = (d8g) zsf.a(parcel, d8g.CREATOR);
                throw ayb.n(parcel);
            case 9:
                m8g m8gVar = (m8g) zsf.a(parcel, m8g.CREATOR);
                throw ayb.n(parcel);
            case 10:
                b7g b7gVar = (b7g) zsf.a(parcel, b7g.CREATOR);
                throw ayb.n(parcel);
            case 11:
                Status status = (Status) zsf.a(parcel, Status.CREATOR);
                zsf.b(parcel);
                U();
                break;
            case 12:
                qpg qpgVar = (qpg) zsf.a(parcel, qpg.CREATOR);
                throw ayb.n(parcel);
            case 13:
                q6g q6gVar = (q6g) zsf.a(parcel, q6g.CREATOR);
                throw ayb.n(parcel);
            case 14:
                glg glgVar = (glg) zsf.a(parcel, glg.CREATOR);
                throw ayb.n(parcel);
            case 15:
                auf aufVar = (auf) zsf.a(parcel, auf.CREATOR);
                throw ayb.n(parcel);
            case 16:
                auf aufVar2 = (auf) zsf.a(parcel, auf.CREATOR);
                throw ayb.n(parcel);
            case 17:
                h3g h3gVar = (h3g) zsf.a(parcel, h3g.CREATOR);
                throw ayb.n(parcel);
            case 18:
                t3g t3gVar = (t3g) zsf.a(parcel, t3g.CREATOR);
                throw ayb.n(parcel);
            case 19:
                qrf qrfVar = (qrf) zsf.a(parcel, qrf.CREATOR);
                throw ayb.n(parcel);
            case 20:
                asf asfVar = (asf) zsf.a(parcel, asf.CREATOR);
                throw ayb.n(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                v2g v2gVar = (v2g) zsf.a(parcel, v2g.CREATOR);
                throw ayb.n(parcel);
            case 23:
                k2g k2gVar = (k2g) zsf.a(parcel, k2g.CREATOR);
                throw ayb.n(parcel);
            case 26:
                pag pagVar = (pag) zsf.a(parcel, pag.CREATOR);
                throw ayb.n(parcel);
            case 27:
                ong ongVar = (ong) zsf.a(parcel, ong.CREATOR);
                throw ayb.n(parcel);
            case 28:
                g4g g4gVar = (g4g) zsf.a(parcel, g4g.CREATOR);
                throw ayb.n(parcel);
            case 29:
                p5g p5gVar = (p5g) zsf.a(parcel, p5g.CREATOR);
                throw ayb.n(parcel);
            case 30:
                r4g r4gVar = (r4g) zsf.a(parcel, r4g.CREATOR);
                throw ayb.n(parcel);
            case 34:
                mog mogVar = (mog) zsf.a(parcel, mog.CREATOR);
                throw ayb.n(parcel);
            case 35:
                t7g t7gVar = (t7g) zsf.a(parcel, t7g.CREATOR);
                throw ayb.n(parcel);
            case 36:
                emg emgVar = (emg) zsf.a(parcel, emg.CREATOR);
                throw ayb.n(parcel);
            case 37:
                v5g v5gVar = (v5g) zsf.a(parcel, v5g.CREATOR);
                throw ayb.n(parcel);
            case 38:
                quf qufVar = (quf) zsf.a(parcel, quf.CREATOR);
                throw ayb.n(parcel);
            case 39:
                w8g w8gVar = (w8g) zsf.a(parcel, w8g.CREATOR);
                throw ayb.n(parcel);
            case 40:
                zkh zkhVar = (zkh) zsf.a(parcel, zkh.CREATOR);
                throw ayb.n(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
