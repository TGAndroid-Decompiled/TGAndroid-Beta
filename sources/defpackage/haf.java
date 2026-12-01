package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class haf implements Parcelable.Creator {
    public final byte a;

    public haf(byte b) {
        this.a = b;
    }

    public static void a(ux4 ux4Var, Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        int i2 = ux4Var.a;
        u3f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = ux4Var.b;
        u3f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = ux4Var.c;
        u3f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        u3f.l(parcel, 4, ux4Var.d);
        u3f.f(parcel, 5, ux4Var.e);
        u3f.o(parcel, 6, ux4Var.f, i);
        u3f.b(parcel, 7, ux4Var.h);
        u3f.k(parcel, 8, ux4Var.n, i);
        u3f.o(parcel, 10, ux4Var.r, i);
        u3f.o(parcel, 11, ux4Var.s, i);
        boolean z = ux4Var.w;
        u3f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = ux4Var.x;
        u3f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = ux4Var.y;
        u3f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u3f.l(parcel, 15, ux4Var.E);
        u3f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.haf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new r6f[i];
            case 1:
                return new ux4[i];
            case 2:
                return new o50[i];
            case 3:
                return new t6f[i];
            case 4:
                return new faf[i];
            case 5:
                return new hf0[i];
            case 6:
                return new baf[i];
            case 7:
                return new zd1[i];
            case 8:
                return new du5[i];
            case 9:
                return new pyc[i];
            case 10:
                return new igf[i];
            case 11:
                return new ngf[i];
            case 12:
                return new bff[i];
            case 13:
                return new fff[i];
            case 14:
                return new gff[i];
            case 15:
                return new f61[i];
            case 16:
                return new qw5[i];
            case 17:
                return new kjf[i];
            case 18:
                return new ljf[i];
            case 19:
                return new qjf[i];
            case 20:
                return new ol6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new jlf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new bnf[i];
            case 25:
                return new cnf[i];
            case 26:
                return new vmf[i];
            case 27:
                return new jpf[i];
            case 28:
                return new vpf[i];
            default:
                return new xpf[i];
        }
    }
}
