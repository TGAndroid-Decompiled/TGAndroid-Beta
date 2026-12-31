package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class kdi implements Parcelable.Creator {
    public final byte a;

    public kdi(byte b) {
        this.a = b;
    }

    public static void a(jy4 jy4Var, Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        int i2 = jy4Var.a;
        o8i.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = jy4Var.b;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = jy4Var.c;
        o8i.q(parcel, 3, 4);
        parcel.writeInt(i4);
        o8i.l(parcel, 4, jy4Var.d);
        o8i.f(parcel, 5, jy4Var.e);
        o8i.o(parcel, 6, jy4Var.f, i);
        o8i.b(parcel, 7, jy4Var.h);
        o8i.k(parcel, 8, jy4Var.n, i);
        o8i.o(parcel, 10, jy4Var.r, i);
        o8i.o(parcel, 11, jy4Var.s, i);
        boolean z = jy4Var.w;
        o8i.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = jy4Var.x;
        o8i.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = jy4Var.y;
        o8i.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        o8i.l(parcel, 15, jy4Var.H);
        o8i.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdi.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new v9i[i];
            case 1:
                return new jy4[i];
            case 2:
                return new b70[i];
            case 3:
                return new x9i[i];
            case 4:
                return new idi[i];
            case 5:
                return new qg0[i];
            case 6:
                return new edi[i];
            case 7:
                return new ne1[i];
            case 8:
                return new uu5[i];
            case 9:
                return new k2g[i];
            case 10:
                return new lji[i];
            case 11:
                return new qji[i];
            case 12:
                return new eii[i];
            case 13:
                return new iii[i];
            case 14:
                return new jii[i];
            case 15:
                return new b71[i];
            case 16:
                return new dx5[i];
            case 17:
                return new lmi[i];
            case 18:
                return new mmi[i];
            case 19:
                return new rmi[i];
            case 20:
                return new km6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new koi[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new cqi[i];
            case 25:
                return new dqi[i];
            case 26:
                return new wpi[i];
            case 27:
                return new ksi[i];
            case 28:
                return new wsi[i];
            default:
                return new ysi[i];
        }
    }
}
