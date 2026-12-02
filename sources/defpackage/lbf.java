package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class lbf implements Parcelable.Creator {
    public final byte a;

    public lbf(byte b) {
        this.a = b;
    }

    public static void a(py4 py4Var, Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        int i2 = py4Var.a;
        w4f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = py4Var.b;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = py4Var.c;
        w4f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        w4f.l(parcel, 4, py4Var.d);
        w4f.f(parcel, 5, py4Var.e);
        w4f.o(parcel, 6, py4Var.f, i);
        w4f.b(parcel, 7, py4Var.h);
        w4f.k(parcel, 8, py4Var.n, i);
        w4f.o(parcel, 10, py4Var.r, i);
        w4f.o(parcel, 11, py4Var.s, i);
        boolean z = py4Var.w;
        w4f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = py4Var.x;
        w4f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = py4Var.y;
        w4f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        w4f.l(parcel, 15, py4Var.E);
        w4f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lbf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new u7f[i];
            case 1:
                return new py4[i];
            case 2:
                return new b60[i];
            case 3:
                return new w7f[i];
            case 4:
                return new jbf[i];
            case 5:
                return new uf0[i];
            case 6:
                return new fbf[i];
            case 7:
                return new le1[i];
            case 8:
                return new yu5[i];
            case 9:
                return new ozc[i];
            case 10:
                return new mhf[i];
            case 11:
                return new rhf[i];
            case 12:
                return new fgf[i];
            case 13:
                return new jgf[i];
            case 14:
                return new kgf[i];
            case 15:
                return new r61[i];
            case 16:
                return new lx5[i];
            case 17:
                return new okf[i];
            case 18:
                return new pkf[i];
            case 19:
                return new ukf[i];
            case 20:
                return new jm6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new nmf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new fof[i];
            case 25:
                return new gof[i];
            case 26:
                return new znf[i];
            case 27:
                return new nqf[i];
            case 28:
                return new zqf[i];
            default:
                return new brf[i];
        }
    }
}
