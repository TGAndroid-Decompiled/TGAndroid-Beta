package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class laf implements Parcelable.Creator {
    public final byte a;

    public laf(byte b) {
        this.a = b;
    }

    public static void a(ux4 ux4Var, Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = ux4Var.a;
        y3f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = ux4Var.b;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = ux4Var.c;
        y3f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        y3f.l(parcel, 4, ux4Var.d);
        y3f.f(parcel, 5, ux4Var.e);
        y3f.o(parcel, 6, ux4Var.f, i);
        y3f.b(parcel, 7, ux4Var.h);
        y3f.k(parcel, 8, ux4Var.n, i);
        y3f.o(parcel, 10, ux4Var.r, i);
        y3f.o(parcel, 11, ux4Var.s, i);
        boolean z = ux4Var.w;
        y3f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = ux4Var.x;
        y3f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = ux4Var.y;
        y3f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        y3f.l(parcel, 15, ux4Var.E);
        y3f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.laf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new v6f[i];
            case 1:
                return new ux4[i];
            case 2:
                return new o50[i];
            case 3:
                return new x6f[i];
            case 4:
                return new jaf[i];
            case 5:
                return new hf0[i];
            case 6:
                return new faf[i];
            case 7:
                return new zd1[i];
            case 8:
                return new du5[i];
            case 9:
                return new tyc[i];
            case 10:
                return new mgf[i];
            case 11:
                return new rgf[i];
            case 12:
                return new fff[i];
            case 13:
                return new jff[i];
            case 14:
                return new kff[i];
            case 15:
                return new f61[i];
            case 16:
                return new qw5[i];
            case 17:
                return new ojf[i];
            case 18:
                return new pjf[i];
            case 19:
                return new ujf[i];
            case 20:
                return new ol6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new nlf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new fnf[i];
            case 25:
                return new gnf[i];
            case 26:
                return new zmf[i];
            case 27:
                return new npf[i];
            case 28:
                return new zpf[i];
            default:
                return new bqf[i];
        }
    }
}
