package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class iff implements Parcelable.Creator {
    public final byte a;

    public iff(byte b) {
        this.a = b;
    }

    public static void a(uz4 uz4Var, Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = uz4Var.a;
        c9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = uz4Var.b;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = uz4Var.c;
        c9f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        c9f.l(parcel, 4, uz4Var.d);
        c9f.f(parcel, 5, uz4Var.e);
        c9f.o(parcel, 6, uz4Var.f, i);
        c9f.b(parcel, 7, uz4Var.h);
        c9f.k(parcel, 8, uz4Var.n, i);
        c9f.o(parcel, 10, uz4Var.r, i);
        c9f.o(parcel, 11, uz4Var.s, i);
        boolean z = uz4Var.w;
        c9f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = uz4Var.x;
        c9f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = uz4Var.y;
        c9f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        c9f.l(parcel, 15, uz4Var.E);
        c9f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iff.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new sbf[i];
            case 1:
                return new uz4[i];
            case 2:
                return new n60[i];
            case 3:
                return new ubf[i];
            case 4:
                return new gff[i];
            case 5:
                return new gg0[i];
            case 6:
                return new cff[i];
            case 7:
                return new ze1[i];
            case 8:
                return new kx5[i];
            case 9:
                return new o3d[i];
            case 10:
                return new jlf[i];
            case 11:
                return new olf[i];
            case 12:
                return new ckf[i];
            case 13:
                return new gkf[i];
            case 14:
                return new hkf[i];
            case 15:
                return new f71[i];
            case 16:
                return new yz5[i];
            case 17:
                return new lof[i];
            case 18:
                return new mof[i];
            case 19:
                return new rof[i];
            case 20:
                return new ap6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new lqf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new dsf[i];
            case 25:
                return new esf[i];
            case 26:
                return new xrf[i];
            case 27:
                return new luf[i];
            case 28:
                return new xuf[i];
            default:
                return new zuf[i];
        }
    }
}
