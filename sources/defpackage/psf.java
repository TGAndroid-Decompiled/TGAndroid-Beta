package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class psf implements Parcelable.Creator {
    public final byte a;

    public psf(byte b) {
        this.a = b;
    }

    public static void a(e55 e55Var, Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = e55Var.a;
        umf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = e55Var.b;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = e55Var.c;
        umf.q(parcel, 3, 4);
        parcel.writeInt(i4);
        umf.l(parcel, 4, e55Var.d);
        umf.f(parcel, 5, e55Var.e);
        umf.o(parcel, 6, e55Var.f, i);
        umf.b(parcel, 7, e55Var.h);
        umf.k(parcel, 8, e55Var.n, i);
        umf.o(parcel, 10, e55Var.r, i);
        umf.o(parcel, 11, e55Var.s, i);
        boolean z = e55Var.w;
        umf.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = e55Var.x;
        umf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = e55Var.y;
        umf.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        umf.l(parcel, 15, e55Var.H);
        umf.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.psf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zof[i];
            case 1:
                return new e55[i];
            case 2:
                return new y70[i];
            case 3:
                return new bpf[i];
            case 4:
                return new nsf[i];
            case 5:
                return new sh0[i];
            case 6:
                return new jsf[i];
            case 7:
                return new qg1[i];
            case 8:
                return new z36[i];
            case 9:
                return new xgd[i];
            case 10:
                return new qyf[i];
            case 11:
                return new vyf[i];
            case 12:
                return new kxf[i];
            case 13:
                return new oxf[i];
            case 14:
                return new pxf[i];
            case 15:
                return new w81[i];
            case 16:
                return new o66[i];
            case 17:
                return new s1g[i];
            case 18:
                return new t1g[i];
            case 19:
                return new y1g[i];
            case 20:
                return new vv6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new r3g[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new j5g[i];
            case 25:
                return new k5g[i];
            case 26:
                return new d5g[i];
            case 27:
                return new r7g[i];
            case 28:
                return new d8g[i];
            default:
                return new f8g[i];
        }
    }
}
