package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class fdf implements Parcelable.Creator {
    public final byte a;

    public fdf(byte b) {
        this.a = b;
    }

    public static void a(ez4 ez4Var, Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = ez4Var.a;
        u6f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = ez4Var.b;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = ez4Var.c;
        u6f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        u6f.l(parcel, 4, ez4Var.d);
        u6f.f(parcel, 5, ez4Var.e);
        u6f.o(parcel, 6, ez4Var.f, i);
        u6f.b(parcel, 7, ez4Var.h);
        u6f.k(parcel, 8, ez4Var.n, i);
        u6f.o(parcel, 10, ez4Var.r, i);
        u6f.o(parcel, 11, ez4Var.s, i);
        boolean z = ez4Var.w;
        u6f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = ez4Var.x;
        u6f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = ez4Var.y;
        u6f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u6f.l(parcel, 15, ez4Var.E);
        u6f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fdf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new o9f[i];
            case 1:
                return new ez4[i];
            case 2:
                return new h60[i];
            case 3:
                return new q9f[i];
            case 4:
                return new ddf[i];
            case 5:
                return new ag0[i];
            case 6:
                return new zcf[i];
            case 7:
                return new re1[i];
            case 8:
                return new mv5[i];
            case 9:
                return new k1d[i];
            case 10:
                return new gjf[i];
            case 11:
                return new ljf[i];
            case 12:
                return new zhf[i];
            case 13:
                return new dif[i];
            case 14:
                return new eif[i];
            case 15:
                return new x61[i];
            case 16:
                return new zx5[i];
            case 17:
                return new imf[i];
            case 18:
                return new jmf[i];
            case 19:
                return new omf[i];
            case 20:
                return new zm6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new hof[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new zpf[i];
            case 25:
                return new aqf[i];
            case 26:
                return new tpf[i];
            case 27:
                return new hsf[i];
            case 28:
                return new tsf[i];
            default:
                return new vsf[i];
        }
    }
}
