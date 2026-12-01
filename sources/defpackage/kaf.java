package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class kaf implements Parcelable.Creator {
    public final byte a;

    public kaf(byte b) {
        this.a = b;
    }

    public static void a(vx4 vx4Var, Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        int i2 = vx4Var.a;
        x3f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = vx4Var.b;
        x3f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = vx4Var.c;
        x3f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        x3f.l(parcel, 4, vx4Var.d);
        x3f.f(parcel, 5, vx4Var.e);
        x3f.o(parcel, 6, vx4Var.f, i);
        x3f.b(parcel, 7, vx4Var.h);
        x3f.k(parcel, 8, vx4Var.n, i);
        x3f.o(parcel, 10, vx4Var.r, i);
        x3f.o(parcel, 11, vx4Var.s, i);
        boolean z = vx4Var.w;
        x3f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = vx4Var.x;
        x3f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = vx4Var.y;
        x3f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        x3f.l(parcel, 15, vx4Var.E);
        x3f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kaf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new u6f[i];
            case 1:
                return new vx4[i];
            case 2:
                return new o50[i];
            case 3:
                return new w6f[i];
            case 4:
                return new iaf[i];
            case 5:
                return new hf0[i];
            case 6:
                return new eaf[i];
            case 7:
                return new zd1[i];
            case 8:
                return new eu5[i];
            case 9:
                return new syc[i];
            case 10:
                return new lgf[i];
            case 11:
                return new qgf[i];
            case 12:
                return new eff[i];
            case 13:
                return new iff[i];
            case 14:
                return new jff[i];
            case 15:
                return new f61[i];
            case 16:
                return new rw5[i];
            case 17:
                return new njf[i];
            case 18:
                return new ojf[i];
            case 19:
                return new tjf[i];
            case 20:
                return new pl6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new mlf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new enf[i];
            case 25:
                return new fnf[i];
            case 26:
                return new ymf[i];
            case 27:
                return new mpf[i];
            case 28:
                return new ypf[i];
            default:
                return new aqf[i];
        }
    }
}
