package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class cbg extends h5g implements IInterface {
    public cbg() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(zih zihVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                j0h j0hVar = (j0h) bng.a(parcel, j0h.CREATOR);
                throw mob.o(parcel);
            case 3:
                rgh rghVar = (rgh) bng.a(parcel, rgh.CREATOR);
                throw mob.o(parcel);
            case 4:
                m1h m1hVar = (m1h) bng.a(parcel, m1h.CREATOR);
                throw mob.o(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) bng.a(parcel, DataHolder.CREATOR);
                throw mob.o(parcel);
            case 6:
                bwg bwgVar = (bwg) bng.a(parcel, bwg.CREATOR);
                throw mob.o(parcel);
            case 7:
                bng.b(parcel);
                T((zih) bng.a(parcel, zih.CREATOR));
                break;
            case 8:
                f2h f2hVar = (f2h) bng.a(parcel, f2h.CREATOR);
                throw mob.o(parcel);
            case 9:
                o2h o2hVar = (o2h) bng.a(parcel, o2h.CREATOR);
                throw mob.o(parcel);
            case 10:
                d1h d1hVar = (d1h) bng.a(parcel, d1h.CREATOR);
                throw mob.o(parcel);
            case 11:
                Status status = (Status) bng.a(parcel, Status.CREATOR);
                bng.b(parcel);
                U();
                break;
            case 12:
                rjh rjhVar = (rjh) bng.a(parcel, rjh.CREATOR);
                throw mob.o(parcel);
            case 13:
                s0h s0hVar = (s0h) bng.a(parcel, s0h.CREATOR);
                throw mob.o(parcel);
            case 14:
                hfh hfhVar = (hfh) bng.a(parcel, hfh.CREATOR);
                throw mob.o(parcel);
            case 15:
                cog cogVar = (cog) bng.a(parcel, cog.CREATOR);
                throw mob.o(parcel);
            case 16:
                cog cogVar2 = (cog) bng.a(parcel, cog.CREATOR);
                throw mob.o(parcel);
            case 17:
                jxg jxgVar = (jxg) bng.a(parcel, jxg.CREATOR);
                throw mob.o(parcel);
            case 18:
                vxg vxgVar = (vxg) bng.a(parcel, vxg.CREATOR);
                throw mob.o(parcel);
            case 19:
                slg slgVar = (slg) bng.a(parcel, slg.CREATOR);
                throw mob.o(parcel);
            case 20:
                cmg cmgVar = (cmg) bng.a(parcel, cmg.CREATOR);
                throw mob.o(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                xwg xwgVar = (xwg) bng.a(parcel, xwg.CREATOR);
                throw mob.o(parcel);
            case 23:
                mwg mwgVar = (mwg) bng.a(parcel, mwg.CREATOR);
                throw mob.o(parcel);
            case 26:
                r4h r4hVar = (r4h) bng.a(parcel, r4h.CREATOR);
                throw mob.o(parcel);
            case 27:
                phh phhVar = (phh) bng.a(parcel, phh.CREATOR);
                throw mob.o(parcel);
            case 28:
                iyg iygVar = (iyg) bng.a(parcel, iyg.CREATOR);
                throw mob.o(parcel);
            case 29:
                qzg qzgVar = (qzg) bng.a(parcel, qzg.CREATOR);
                throw mob.o(parcel);
            case 30:
                tyg tygVar = (tyg) bng.a(parcel, tyg.CREATOR);
                throw mob.o(parcel);
            case 34:
                nih nihVar = (nih) bng.a(parcel, nih.CREATOR);
                throw mob.o(parcel);
            case 35:
                v1h v1hVar = (v1h) bng.a(parcel, v1h.CREATOR);
                throw mob.o(parcel);
            case 36:
                fgh fghVar = (fgh) bng.a(parcel, fgh.CREATOR);
                throw mob.o(parcel);
            case 37:
                wzg wzgVar = (wzg) bng.a(parcel, wzg.CREATOR);
                throw mob.o(parcel);
            case 38:
                rog rogVar = (rog) bng.a(parcel, rog.CREATOR);
                throw mob.o(parcel);
            case 39:
                y2h y2hVar = (y2h) bng.a(parcel, y2h.CREATOR);
                throw mob.o(parcel);
            case 40:
                afi afiVar = (afi) bng.a(parcel, afi.CREATOR);
                throw mob.o(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
