package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class sig extends xcg implements IInterface {
    public sig() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(nqh nqhVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                x7h x7hVar = (x7h) qug.a(parcel, x7h.CREATOR);
                throw loa.p(parcel);
            case 3:
                foh fohVar = (foh) qug.a(parcel, foh.CREATOR);
                throw loa.p(parcel);
            case 4:
                a9h a9hVar = (a9h) qug.a(parcel, a9h.CREATOR);
                throw loa.p(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) qug.a(parcel, DataHolder.CREATOR);
                throw loa.p(parcel);
            case 6:
                p3h p3hVar = (p3h) qug.a(parcel, p3h.CREATOR);
                throw loa.p(parcel);
            case 7:
                qug.b(parcel);
                T((nqh) qug.a(parcel, nqh.CREATOR));
                break;
            case 8:
                t9h t9hVar = (t9h) qug.a(parcel, t9h.CREATOR);
                throw loa.p(parcel);
            case 9:
                cah cahVar = (cah) qug.a(parcel, cah.CREATOR);
                throw loa.p(parcel);
            case 10:
                r8h r8hVar = (r8h) qug.a(parcel, r8h.CREATOR);
                throw loa.p(parcel);
            case 11:
                Status status = (Status) qug.a(parcel, Status.CREATOR);
                qug.b(parcel);
                U();
                break;
            case 12:
                frh frhVar = (frh) qug.a(parcel, frh.CREATOR);
                throw loa.p(parcel);
            case 13:
                g8h g8hVar = (g8h) qug.a(parcel, g8h.CREATOR);
                throw loa.p(parcel);
            case 14:
                wmh wmhVar = (wmh) qug.a(parcel, wmh.CREATOR);
                throw loa.p(parcel);
            case 15:
                rvg rvgVar = (rvg) qug.a(parcel, rvg.CREATOR);
                throw loa.p(parcel);
            case 16:
                rvg rvgVar2 = (rvg) qug.a(parcel, rvg.CREATOR);
                throw loa.p(parcel);
            case 17:
                x4h x4hVar = (x4h) qug.a(parcel, x4h.CREATOR);
                throw loa.p(parcel);
            case 18:
                j5h j5hVar = (j5h) qug.a(parcel, j5h.CREATOR);
                throw loa.p(parcel);
            case 19:
                htg htgVar = (htg) qug.a(parcel, htg.CREATOR);
                throw loa.p(parcel);
            case 20:
                rtg rtgVar = (rtg) qug.a(parcel, rtg.CREATOR);
                throw loa.p(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                l4h l4hVar = (l4h) qug.a(parcel, l4h.CREATOR);
                throw loa.p(parcel);
            case 23:
                a4h a4hVar = (a4h) qug.a(parcel, a4h.CREATOR);
                throw loa.p(parcel);
            case 26:
                fch fchVar = (fch) qug.a(parcel, fch.CREATOR);
                throw loa.p(parcel);
            case 27:
                dph dphVar = (dph) qug.a(parcel, dph.CREATOR);
                throw loa.p(parcel);
            case 28:
                w5h w5hVar = (w5h) qug.a(parcel, w5h.CREATOR);
                throw loa.p(parcel);
            case 29:
                e7h e7hVar = (e7h) qug.a(parcel, e7h.CREATOR);
                throw loa.p(parcel);
            case 30:
                h6h h6hVar = (h6h) qug.a(parcel, h6h.CREATOR);
                throw loa.p(parcel);
            case 34:
                bqh bqhVar = (bqh) qug.a(parcel, bqh.CREATOR);
                throw loa.p(parcel);
            case 35:
                j9h j9hVar = (j9h) qug.a(parcel, j9h.CREATOR);
                throw loa.p(parcel);
            case 36:
                unh unhVar = (unh) qug.a(parcel, unh.CREATOR);
                throw loa.p(parcel);
            case 37:
                k7h k7hVar = (k7h) qug.a(parcel, k7h.CREATOR);
                throw loa.p(parcel);
            case 38:
                gwg gwgVar = (gwg) qug.a(parcel, gwg.CREATOR);
                throw loa.p(parcel);
            case 39:
                mah mahVar = (mah) qug.a(parcel, mah.CREATOR);
                throw loa.p(parcel);
            case 40:
                mmi mmiVar = (mmi) qug.a(parcel, mmi.CREATOR);
                throw loa.p(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
