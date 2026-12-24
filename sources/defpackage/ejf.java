package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class ejf implements Parcelable.Creator {
    public final byte a;

    public ejf(byte b) {
        this.a = b;
    }

    public static void a(d05 d05Var, Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        int i2 = d05Var.a;
        ucf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = d05Var.b;
        ucf.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = d05Var.c;
        ucf.q(parcel, 3, 4);
        parcel.writeInt(i4);
        ucf.l(parcel, 4, d05Var.d);
        ucf.f(parcel, 5, d05Var.e);
        ucf.o(parcel, 6, d05Var.f, i);
        ucf.b(parcel, 7, d05Var.h);
        ucf.k(parcel, 8, d05Var.n, i);
        ucf.o(parcel, 10, d05Var.r, i);
        ucf.o(parcel, 11, d05Var.s, i);
        boolean z = d05Var.w;
        ucf.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = d05Var.x;
        ucf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = d05Var.y;
        ucf.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        ucf.l(parcel, 15, d05Var.E);
        ucf.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ejf.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new off[i];
            case 1:
                return new d05[i];
            case 2:
                return new n60[i];
            case 3:
                return new qff[i];
            case 4:
                return new cjf[i];
            case 5:
                return new gg0[i];
            case 6:
                return new yif[i];
            case 7:
                return new ve1[i];
            case 8:
                return new ay5[i];
            case 9:
                return new i7d[i];
            case 10:
                return new fpf[i];
            case 11:
                return new kpf[i];
            case 12:
                return new ynf[i];
            case 13:
                return new cof[i];
            case 14:
                return new dof[i];
            case 15:
                return new c71[i];
            case 16:
                return new o06[i];
            case 17:
                return new hsf[i];
            case 18:
                return new isf[i];
            case 19:
                return new nsf[i];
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
