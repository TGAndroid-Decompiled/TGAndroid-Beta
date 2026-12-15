package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class uff implements Parcelable.Creator {
    public final byte a;

    public uff(byte b) {
        this.a = b;
    }

    public static void a(xz4 xz4Var, Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        int i2 = xz4Var.a;
        o9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = xz4Var.b;
        o9f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = xz4Var.c;
        o9f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        o9f.l(parcel, 4, xz4Var.d);
        o9f.f(parcel, 5, xz4Var.e);
        o9f.o(parcel, 6, xz4Var.f, i);
        o9f.b(parcel, 7, xz4Var.h);
        o9f.k(parcel, 8, xz4Var.n, i);
        o9f.o(parcel, 10, xz4Var.r, i);
        o9f.o(parcel, 11, xz4Var.s, i);
        boolean z = xz4Var.w;
        o9f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = xz4Var.x;
        o9f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = xz4Var.y;
        o9f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        o9f.l(parcel, 15, xz4Var.E);
        o9f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uff.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ecf[i];
            case 1:
                return new xz4[i];
            case 2:
                return new n60[i];
            case 3:
                return new gcf[i];
            case 4:
                return new sff[i];
            case 5:
                return new gg0[i];
            case 6:
                return new off[i];
            case 7:
                return new ze1[i];
            case 8:
                return new nx5[i];
            case 9:
                return new a4d[i];
            case 10:
                return new vlf[i];
            case 11:
                return new amf[i];
            case 12:
                return new okf[i];
            case 13:
                return new skf[i];
            case 14:
                return new tkf[i];
            case 15:
                return new f71[i];
            case 16:
                return new b06[i];
            case 17:
                return new xof[i];
            case 18:
                return new yof[i];
            case 19:
                return new dpf[i];
            case 20:
                return new dp6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new xqf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new psf[i];
            case 25:
                return new qsf[i];
            case 26:
                return new jsf[i];
            case 27:
                return new xuf[i];
            case 28:
                return new jvf[i];
            default:
                return new lvf[i];
        }
    }
}
