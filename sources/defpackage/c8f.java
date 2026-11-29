package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class c8f implements Parcelable.Creator {
    public final byte a;

    public c8f(byte b) {
        this.a = b;
    }

    public static void a(yw4 yw4Var, Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        int i2 = yw4Var.a;
        m1f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = yw4Var.b;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = yw4Var.c;
        m1f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        m1f.l(parcel, 4, yw4Var.d);
        m1f.f(parcel, 5, yw4Var.e);
        m1f.o(parcel, 6, yw4Var.f, i);
        m1f.b(parcel, 7, yw4Var.h);
        m1f.k(parcel, 8, yw4Var.n, i);
        m1f.o(parcel, 10, yw4Var.r, i);
        m1f.o(parcel, 11, yw4Var.s, i);
        boolean z = yw4Var.w;
        m1f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = yw4Var.x;
        m1f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = yw4Var.y;
        m1f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        m1f.l(parcel, 15, yw4Var.E);
        m1f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c8f.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new m4f[i];
            case 1:
                return new yw4[i];
            case 2:
                return new e60[i];
            case 3:
                return new o4f[i];
            case 4:
                return new a8f[i];
            case 5:
                return new xf0[i];
            case 6:
                return new w7f[i];
            case 7:
                return new me1[i];
            case 8:
                return new ys5[i];
            case 9:
                return new nwc[i];
            case 10:
                return new def[i];
            case 11:
                return new ief[i];
            case 12:
                return new wcf[i];
            case 13:
                return new adf[i];
            case 14:
                return new bdf[i];
            case 15:
                return new t61[i];
            case 16:
                return new kv5[i];
            case 17:
                return new fhf[i];
            case 18:
                return new ghf[i];
            case 19:
                return new lhf[i];
            case 20:
                return new ik6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new ejf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new wkf[i];
            case 25:
                return new xkf[i];
            case 26:
                return new qkf[i];
            case 27:
                return new enf[i];
            case 28:
                return new qnf[i];
            default:
                return new snf[i];
        }
    }
}
