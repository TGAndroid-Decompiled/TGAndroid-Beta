package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class i7g extends n1g implements IInterface {
    public i7g() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(ffh ffhVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                pwg pwgVar = (pwg) hjg.a(parcel, pwg.CREATOR);
                throw emb.o(parcel);
            case 3:
                xch xchVar = (xch) hjg.a(parcel, xch.CREATOR);
                throw emb.o(parcel);
            case 4:
                sxg sxgVar = (sxg) hjg.a(parcel, sxg.CREATOR);
                throw emb.o(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) hjg.a(parcel, DataHolder.CREATOR);
                throw emb.o(parcel);
            case 6:
                gsg gsgVar = (gsg) hjg.a(parcel, gsg.CREATOR);
                throw emb.o(parcel);
            case 7:
                hjg.b(parcel);
                T((ffh) hjg.a(parcel, ffh.CREATOR));
                break;
            case 8:
                lyg lygVar = (lyg) hjg.a(parcel, lyg.CREATOR);
                throw emb.o(parcel);
            case 9:
                uyg uygVar = (uyg) hjg.a(parcel, uyg.CREATOR);
                throw emb.o(parcel);
            case 10:
                jxg jxgVar = (jxg) hjg.a(parcel, jxg.CREATOR);
                throw emb.o(parcel);
            case 11:
                Status status = (Status) hjg.a(parcel, Status.CREATOR);
                hjg.b(parcel);
                U();
                break;
            case 12:
                xfh xfhVar = (xfh) hjg.a(parcel, xfh.CREATOR);
                throw emb.o(parcel);
            case 13:
                ywg ywgVar = (ywg) hjg.a(parcel, ywg.CREATOR);
                throw emb.o(parcel);
            case 14:
                obh obhVar = (obh) hjg.a(parcel, obh.CREATOR);
                throw emb.o(parcel);
            case 15:
                ikg ikgVar = (ikg) hjg.a(parcel, ikg.CREATOR);
                throw emb.o(parcel);
            case 16:
                ikg ikgVar2 = (ikg) hjg.a(parcel, ikg.CREATOR);
                throw emb.o(parcel);
            case 17:
                otg otgVar = (otg) hjg.a(parcel, otg.CREATOR);
                throw emb.o(parcel);
            case 18:
                aug augVar = (aug) hjg.a(parcel, aug.CREATOR);
                throw emb.o(parcel);
            case 19:
                yhg yhgVar = (yhg) hjg.a(parcel, yhg.CREATOR);
                throw emb.o(parcel);
            case 20:
                iig iigVar = (iig) hjg.a(parcel, iig.CREATOR);
                throw emb.o(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                ctg ctgVar = (ctg) hjg.a(parcel, ctg.CREATOR);
                throw emb.o(parcel);
            case 23:
                rsg rsgVar = (rsg) hjg.a(parcel, rsg.CREATOR);
                throw emb.o(parcel);
            case 26:
                x0h x0hVar = (x0h) hjg.a(parcel, x0h.CREATOR);
                throw emb.o(parcel);
            case 27:
                vdh vdhVar = (vdh) hjg.a(parcel, vdh.CREATOR);
                throw emb.o(parcel);
            case 28:
                nug nugVar = (nug) hjg.a(parcel, nug.CREATOR);
                throw emb.o(parcel);
            case 29:
                wvg wvgVar = (wvg) hjg.a(parcel, wvg.CREATOR);
                throw emb.o(parcel);
            case 30:
                yug yugVar = (yug) hjg.a(parcel, yug.CREATOR);
                throw emb.o(parcel);
            case 34:
                teh tehVar = (teh) hjg.a(parcel, teh.CREATOR);
                throw emb.o(parcel);
            case 35:
                byg bygVar = (byg) hjg.a(parcel, byg.CREATOR);
                throw emb.o(parcel);
            case 36:
                lch lchVar = (lch) hjg.a(parcel, lch.CREATOR);
                throw emb.o(parcel);
            case 37:
                cwg cwgVar = (cwg) hjg.a(parcel, cwg.CREATOR);
                throw emb.o(parcel);
            case 38:
                xkg xkgVar = (xkg) hjg.a(parcel, xkg.CREATOR);
                throw emb.o(parcel);
            case 39:
                ezg ezgVar = (ezg) hjg.a(parcel, ezg.CREATOR);
                throw emb.o(parcel);
            case 40:
                hbi hbiVar = (hbi) hjg.a(parcel, hbi.CREATOR);
                throw emb.o(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
