package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class fjf implements Parcelable.Creator {
    public final byte a;

    public fjf(byte b) {
        this.a = b;
    }

    public static void a(d05 d05Var, Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        int i2 = d05Var.a;
        vcf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = d05Var.b;
        vcf.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = d05Var.c;
        vcf.q(parcel, 3, 4);
        parcel.writeInt(i4);
        vcf.l(parcel, 4, d05Var.d);
        vcf.f(parcel, 5, d05Var.e);
        vcf.o(parcel, 6, d05Var.f, i);
        vcf.b(parcel, 7, d05Var.h);
        vcf.k(parcel, 8, d05Var.n, i);
        vcf.o(parcel, 10, d05Var.r, i);
        vcf.o(parcel, 11, d05Var.s, i);
        boolean z = d05Var.w;
        vcf.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = d05Var.x;
        vcf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = d05Var.y;
        vcf.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        vcf.l(parcel, 15, d05Var.E);
        vcf.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fjf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new pff[i];
            case 1:
                return new d05[i];
            case 2:
                return new n60[i];
            case 3:
                return new rff[i];
            case 4:
                return new djf[i];
            case 5:
                return new gg0[i];
            case 6:
                return new zif[i];
            case 7:
                return new ve1[i];
            case 8:
                return new ay5[i];
            case 9:
                return new i7d[i];
            case 10:
                return new gpf[i];
            case 11:
                return new lpf[i];
            case 12:
                return new znf[i];
            case 13:
                return new dof[i];
            case 14:
                return new eof[i];
            case 15:
                return new c71[i];
            case 16:
                return new o06[i];
            case 17:
                return new isf[i];
            case 18:
                return new jsf[i];
            case 19:
                return new osf[i];
            case 20:
                return new tp6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new huf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new zvf[i];
            case 25:
                return new awf[i];
            case 26:
                return new tvf[i];
            case 27:
                return new hyf[i];
            case 28:
                return new tyf[i];
            default:
                return new vyf[i];
        }
    }
}
