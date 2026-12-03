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

    public static void a(oy4 oy4Var, Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        int i2 = oy4Var.a;
        v4f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = oy4Var.b;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = oy4Var.c;
        v4f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        v4f.l(parcel, 4, oy4Var.d);
        v4f.f(parcel, 5, oy4Var.e);
        v4f.o(parcel, 6, oy4Var.f, i);
        v4f.b(parcel, 7, oy4Var.h);
        v4f.k(parcel, 8, oy4Var.n, i);
        v4f.o(parcel, 10, oy4Var.r, i);
        v4f.o(parcel, 11, oy4Var.s, i);
        boolean z = oy4Var.w;
        v4f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = oy4Var.x;
        v4f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = oy4Var.y;
        v4f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        v4f.l(parcel, 15, oy4Var.E);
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
                return new oy4[i];
            case 2:
                return new b60[i];
            case 3:
                return new v7f[i];
            case 4:
                return new ibf[i];
            case 5:
                return new uf0[i];
            case 6:
                return new ebf[i];
            case 7:
                return new le1[i];
            case 8:
                return new xu5[i];
            case 9:
                return new nzc[i];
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
                return new r61[i];
            case 16:
                return new kx5[i];
            case 17:
                return new nkf[i];
            case 18:
                return new okf[i];
            case 19:
                return new tkf[i];
            case 20:
                return new im6[i];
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
