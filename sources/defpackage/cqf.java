package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class cqf implements Parcelable.Creator {
    public final byte a;

    public cqf(byte b) {
        this.a = b;
    }

    public static void a(a45 a45Var, Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = a45Var.a;
        hkf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = a45Var.b;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = a45Var.c;
        hkf.q(parcel, 3, 4);
        parcel.writeInt(i4);
        hkf.l(parcel, 4, a45Var.d);
        hkf.f(parcel, 5, a45Var.e);
        hkf.o(parcel, 6, a45Var.f, i);
        hkf.b(parcel, 7, a45Var.h);
        hkf.k(parcel, 8, a45Var.n, i);
        hkf.o(parcel, 10, a45Var.r, i);
        hkf.o(parcel, 11, a45Var.s, i);
        boolean z = a45Var.w;
        hkf.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = a45Var.x;
        hkf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = a45Var.y;
        hkf.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        hkf.l(parcel, 15, a45Var.H);
        hkf.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cqf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new mmf[i];
            case 1:
                return new a45[i];
            case 2:
                return new y60[i];
            case 3:
                return new omf[i];
            case 4:
                return new aqf[i];
            case 5:
                return new rg0[i];
            case 6:
                return new wpf[i];
            case 7:
                return new qf1[i];
            case 8:
                return new s26[i];
            case 9:
                return new ked[i];
            case 10:
                return new dwf[i];
            case 11:
                return new iwf[i];
            case 12:
                return new xuf[i];
            case 13:
                return new bvf[i];
            case 14:
                return new cvf[i];
            case 15:
                return new w71[i];
            case 16:
                return new g56[i];
            case 17:
                return new fzf[i];
            case 18:
                return new gzf[i];
            case 19:
                return new mzf[i];
            case 20:
                return new lu6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new f1g[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new x2g[i];
            case 25:
                return new y2g[i];
            case 26:
                return new r2g[i];
            case 27:
                return new f5g[i];
            case 28:
                return new r5g[i];
            default:
                return new t5g[i];
        }
    }
}
