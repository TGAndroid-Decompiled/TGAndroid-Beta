package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class q7f implements Parcelable.Creator {
    public final byte a;

    public q7f(byte b) {
        this.a = b;
    }

    public static void a(dw4 dw4Var, Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        int i2 = dw4Var.a;
        a1f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = dw4Var.b;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = dw4Var.c;
        a1f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        a1f.l(parcel, 4, dw4Var.d);
        a1f.f(parcel, 5, dw4Var.e);
        a1f.o(parcel, 6, dw4Var.f, i);
        a1f.b(parcel, 7, dw4Var.h);
        a1f.k(parcel, 8, dw4Var.n, i);
        a1f.o(parcel, 10, dw4Var.r, i);
        a1f.o(parcel, 11, dw4Var.s, i);
        boolean z = dw4Var.w;
        a1f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = dw4Var.x;
        a1f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = dw4Var.y;
        a1f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        a1f.l(parcel, 15, dw4Var.E);
        a1f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7f.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new a4f[i];
            case 1:
                return new dw4[i];
            case 2:
                return new e50[i];
            case 3:
                return new c4f[i];
            case 4:
                return new o7f[i];
            case 5:
                return new xe0[i];
            case 6:
                return new k7f[i];
            case 7:
                return new nd1[i];
            case 8:
                return new ds5[i];
            case 9:
                return new dwc[i];
            case 10:
                return new rdf[i];
            case 11:
                return new wdf[i];
            case 12:
                return new kcf[i];
            case 13:
                return new ocf[i];
            case 14:
                return new pcf[i];
            case 15:
                return new u51[i];
            case 16:
                return new pu5[i];
            case 17:
                return new tgf[i];
            case 18:
                return new ugf[i];
            case 19:
                return new zgf[i];
            case 20:
                return new nj6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new sif[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new kkf[i];
            case 25:
                return new lkf[i];
            case 26:
                return new ekf[i];
            case 27:
                return new smf[i];
            case 28:
                return new enf[i];
            default:
                return new gnf[i];
        }
    }
}
