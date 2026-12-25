package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class grf implements Parcelable.Creator {
    public final byte a;

    public grf(byte b) {
        this.a = b;
    }

    public static void a(c55 c55Var, Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        int i2 = c55Var.a;
        nlf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = c55Var.b;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = c55Var.c;
        nlf.q(parcel, 3, 4);
        parcel.writeInt(i4);
        nlf.l(parcel, 4, c55Var.d);
        nlf.f(parcel, 5, c55Var.e);
        nlf.o(parcel, 6, c55Var.f, i);
        nlf.b(parcel, 7, c55Var.h);
        nlf.k(parcel, 8, c55Var.n, i);
        nlf.o(parcel, 10, c55Var.r, i);
        nlf.o(parcel, 11, c55Var.s, i);
        boolean z = c55Var.w;
        nlf.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = c55Var.x;
        nlf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = c55Var.y;
        nlf.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        nlf.l(parcel, 15, c55Var.H);
        nlf.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.grf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new qnf[i];
            case 1:
                return new c55[i];
            case 2:
                return new y70[i];
            case 3:
                return new snf[i];
            case 4:
                return new erf[i];
            case 5:
                return new sh0[i];
            case 6:
                return new arf[i];
            case 7:
                return new og1[i];
            case 8:
                return new w36[i];
            case 9:
                return new qfd[i];
            case 10:
                return new hxf[i];
            case 11:
                return new mxf[i];
            case 12:
                return new bwf[i];
            case 13:
                return new fwf[i];
            case 14:
                return new gwf[i];
            case 15:
                return new u81[i];
            case 16:
                return new l66[i];
            case 17:
                return new j0g[i];
            case 18:
                return new k0g[i];
            case 19:
                return new p0g[i];
            case 20:
                return new sv6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new i2g[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new a4g[i];
            case 25:
                return new b4g[i];
            case 26:
                return new u3g[i];
            case 27:
                return new i6g[i];
            case 28:
                return new u6g[i];
            default:
                return new w6g[i];
        }
    }
}
