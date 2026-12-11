package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class qdf implements Parcelable.Creator {
    public final byte a;

    public qdf(byte b) {
        this.a = b;
    }

    public static void a(gz4 gz4Var, Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        int i2 = gz4Var.a;
        i7f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = gz4Var.b;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = gz4Var.c;
        i7f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        i7f.l(parcel, 4, gz4Var.d);
        i7f.f(parcel, 5, gz4Var.e);
        i7f.o(parcel, 6, gz4Var.f, i);
        i7f.b(parcel, 7, gz4Var.h);
        i7f.k(parcel, 8, gz4Var.n, i);
        i7f.o(parcel, 10, gz4Var.r, i);
        i7f.o(parcel, 11, gz4Var.s, i);
        boolean z = gz4Var.w;
        i7f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = gz4Var.x;
        i7f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = gz4Var.y;
        i7f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        i7f.l(parcel, 15, gz4Var.E);
        i7f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qdf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new z9f[i];
            case 1:
                return new gz4[i];
            case 2:
                return new m60[i];
            case 3:
                return new baf[i];
            case 4:
                return new odf[i];
            case 5:
                return new fg0[i];
            case 6:
                return new kdf[i];
            case 7:
                return new ve1[i];
            case 8:
                return new ow5[i];
            case 9:
                return new u1d[i];
            case 10:
                return new rjf[i];
            case 11:
                return new wjf[i];
            case 12:
                return new kif[i];
            case 13:
                return new oif[i];
            case 14:
                return new pif[i];
            case 15:
                return new c71[i];
            case 16:
                return new cz5[i];
            case 17:
                return new tmf[i];
            case 18:
                return new umf[i];
            case 19:
                return new zmf[i];
            case 20:
                return new eo6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new sof[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new kqf[i];
            case 25:
                return new lqf[i];
            case 26:
                return new eqf[i];
            case 27:
                return new ssf[i];
            case 28:
                return new etf[i];
            default:
                return new gtf[i];
        }
    }
}
