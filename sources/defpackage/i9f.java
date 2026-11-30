package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class i9f implements Parcelable.Creator {
    public final byte a;

    public i9f(byte b) {
        this.a = b;
    }

    public static void a(yw4 yw4Var, Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        int i2 = yw4Var.a;
        u2f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = yw4Var.b;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = yw4Var.c;
        u2f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        u2f.l(parcel, 4, yw4Var.d);
        u2f.f(parcel, 5, yw4Var.e);
        u2f.o(parcel, 6, yw4Var.f, i);
        u2f.b(parcel, 7, yw4Var.h);
        u2f.k(parcel, 8, yw4Var.n, i);
        u2f.o(parcel, 10, yw4Var.r, i);
        u2f.o(parcel, 11, yw4Var.s, i);
        boolean z = yw4Var.w;
        u2f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = yw4Var.x;
        u2f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = yw4Var.y;
        u2f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u2f.l(parcel, 15, yw4Var.E);
        u2f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i9f.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new s5f[i];
            case 1:
                return new yw4[i];
            case 2:
                return new e50[i];
            case 3:
                return new u5f[i];
            case 4:
                return new g9f[i];
            case 5:
                return new xe0[i];
            case 6:
                return new c9f[i];
            case 7:
                return new nd1[i];
            case 8:
                return new gt5[i];
            case 9:
                return new oxc[i];
            case 10:
                return new jff[i];
            case 11:
                return new off[i];
            case 12:
                return new cef[i];
            case 13:
                return new gef[i];
            case 14:
                return new hef[i];
            case 15:
                return new u51[i];
            case 16:
                return new sv5[i];
            case 17:
                return new lif[i];
            case 18:
                return new mif[i];
            case 19:
                return new rif[i];
            case 20:
                return new rk6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new kkf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new cmf[i];
            case 25:
                return new dmf[i];
            case 26:
                return new wlf[i];
            case 27:
                return new kof[i];
            case 28:
                return new wof[i];
            default:
                return new yof[i];
        }
    }
}
