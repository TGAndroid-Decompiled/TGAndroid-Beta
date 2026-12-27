package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class vbh implements Parcelable.Creator {
    public final byte a;

    public vbh(byte b) {
        this.a = b;
    }

    public static void a(z45 z45Var, Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = z45Var.a;
        g6h.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = z45Var.b;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = z45Var.c;
        g6h.q(parcel, 3, 4);
        parcel.writeInt(i4);
        g6h.l(parcel, 4, z45Var.d);
        g6h.f(parcel, 5, z45Var.e);
        g6h.o(parcel, 6, z45Var.f, i);
        g6h.b(parcel, 7, z45Var.h);
        g6h.k(parcel, 8, z45Var.n, i);
        g6h.o(parcel, 10, z45Var.r, i);
        g6h.o(parcel, 11, z45Var.s, i);
        boolean z = z45Var.w;
        g6h.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = z45Var.x;
        g6h.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = z45Var.y;
        g6h.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        g6h.l(parcel, 15, z45Var.H);
        g6h.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vbh.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new g8h[i];
            case 1:
                return new z45[i];
            case 2:
                return new w70[i];
            case 3:
                return new i8h[i];
            case 4:
                return new tbh[i];
            case 5:
                return new ph0[i];
            case 6:
                return new pbh[i];
            case 7:
                return new kg1[i];
            case 8:
                return new r36[i];
            case 9:
                return new g0f[i];
            case 10:
                return new xhh[i];
            case 11:
                return new bih[i];
            case 12:
                return new qgh[i];
            case 13:
                return new ugh[i];
            case 14:
                return new vgh[i];
            case 15:
                return new q81[i];
            case 16:
                return new g66[i];
            case 17:
                return new ykh[i];
            case 18:
                return new zkh[i];
            case 19:
                return new elh[i];
            case 20:
                return new ov6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new xmh[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new poh[i];
            case 25:
                return new qoh[i];
            case 26:
                return new joh[i];
            case 27:
                return new yqh[i];
            case 28:
                return new krh[i];
            default:
                return new mrh[i];
        }
    }
}
