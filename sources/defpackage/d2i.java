package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class d2i implements Parcelable.Creator {
    public final byte a;

    public d2i(byte b) {
        this.a = b;
    }

    public static void a(y05 y05Var, Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        int i2 = y05Var.a;
        wwh.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = y05Var.b;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = y05Var.c;
        wwh.q(parcel, 3, 4);
        parcel.writeInt(i4);
        wwh.l(parcel, 4, y05Var.d);
        wwh.f(parcel, 5, y05Var.e);
        wwh.o(parcel, 6, y05Var.f, i);
        wwh.b(parcel, 7, y05Var.h);
        wwh.k(parcel, 8, y05Var.n, i);
        wwh.o(parcel, 10, y05Var.r, i);
        wwh.o(parcel, 11, y05Var.s, i);
        boolean z = y05Var.w;
        wwh.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = y05Var.x;
        wwh.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = y05Var.y;
        wwh.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        wwh.l(parcel, 15, y05Var.H);
        wwh.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d2i.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new nyh[i];
            case 1:
                return new y05[i];
            case 2:
                return new g70[i];
            case 3:
                return new pyh[i];
            case 4:
                return new b2i[i];
            case 5:
                return new wg0[i];
            case 6:
                return new x1i[i];
            case 7:
                return new bf1[i];
            case 8:
                return new dy5[i];
            case 9:
                return new tqf[i];
            case 10:
                return new f8i[i];
            case 11:
                return new k8i[i];
            case 12:
                return new y6i[i];
            case 13:
                return new c7i[i];
            case 14:
                return new d7i[i];
            case 15:
                return new m71[i];
            case 16:
                return new o06[i];
            case 17:
                return new gbi[i];
            case 18:
                return new hbi[i];
            case 19:
                return new mbi[i];
            case 20:
                return new gp6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new fdi[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new xei[i];
            case 25:
                return new yei[i];
            case 26:
                return new rei[i];
            case 27:
                return new fhi[i];
            case 28:
                return new rhi[i];
            default:
                return new thi[i];
        }
    }
}
