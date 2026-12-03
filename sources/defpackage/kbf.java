package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class kbf implements Parcelable.Creator {
    public final byte a;

    public kbf(byte b) {
        this.a = b;
    }

    public static void a(qy4 qy4Var, Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        int i2 = qy4Var.a;
        v4f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = qy4Var.b;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = qy4Var.c;
        v4f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        v4f.l(parcel, 4, qy4Var.d);
        v4f.f(parcel, 5, qy4Var.e);
        v4f.o(parcel, 6, qy4Var.f, i);
        v4f.b(parcel, 7, qy4Var.h);
        v4f.k(parcel, 8, qy4Var.n, i);
        v4f.o(parcel, 10, qy4Var.r, i);
        v4f.o(parcel, 11, qy4Var.s, i);
        boolean z = qy4Var.w;
        v4f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = qy4Var.x;
        v4f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = qy4Var.y;
        v4f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        v4f.l(parcel, 15, qy4Var.E);
        v4f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kbf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new t7f[i];
            case 1:
                return new qy4[i];
            case 2:
                return new c60[i];
            case 3:
                return new v7f[i];
            case 4:
                return new ibf[i];
            case 5:
                return new vf0[i];
            case 6:
                return new ebf[i];
            case 7:
                return new me1[i];
            case 8:
                return new zu5[i];
            case 9:
                return new ozc[i];
            case 10:
                return new lhf[i];
            case 11:
                return new qhf[i];
            case 12:
                return new egf[i];
            case 13:
                return new igf[i];
            case 14:
                return new jgf[i];
            case 15:
                return new s61[i];
            case 16:
                return new mx5[i];
            case 17:
                return new nkf[i];
            case 18:
                return new okf[i];
            case 19:
                return new tkf[i];
            case 20:
                return new km6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new mmf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new eof[i];
            case 25:
                return new fof[i];
            case 26:
                return new ynf[i];
            case 27:
                return new mqf[i];
            case 28:
                return new yqf[i];
            default:
                return new arf[i];
        }
    }
}
