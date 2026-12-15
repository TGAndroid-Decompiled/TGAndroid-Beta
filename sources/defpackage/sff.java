package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.wallet.MaskedWallet;
public final class sff implements Parcelable.Creator {
    public final byte a;

    public sff(byte b) {
        this.a = b;
    }

    public static void a(wz4 wz4Var, Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        int i2 = wz4Var.a;
        m9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = wz4Var.b;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = wz4Var.c;
        m9f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        m9f.l(parcel, 4, wz4Var.d);
        m9f.f(parcel, 5, wz4Var.e);
        m9f.o(parcel, 6, wz4Var.f, i);
        m9f.b(parcel, 7, wz4Var.h);
        m9f.k(parcel, 8, wz4Var.n, i);
        m9f.o(parcel, 10, wz4Var.r, i);
        m9f.o(parcel, 11, wz4Var.s, i);
        boolean z = wz4Var.w;
        m9f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = wz4Var.x;
        m9f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = wz4Var.y;
        m9f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        m9f.l(parcel, 15, wz4Var.E);
        m9f.s(parcel, r);
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sff.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ccf[i];
            case 1:
                return new wz4[i];
            case 2:
                return new n60[i];
            case 3:
                return new ecf[i];
            case 4:
                return new qff[i];
            case 5:
                return new gg0[i];
            case 6:
                return new mff[i];
            case 7:
                return new ze1[i];
            case 8:
                return new mx5[i];
            case 9:
                return new y3d[i];
            case 10:
                return new tlf[i];
            case 11:
                return new ylf[i];
            case 12:
                return new mkf[i];
            case 13:
                return new qkf[i];
            case 14:
                return new rkf[i];
            case 15:
                return new f71[i];
            case 16:
                return new a06[i];
            case 17:
                return new vof[i];
            case 18:
                return new wof[i];
            case 19:
                return new bpf[i];
            case 20:
                return new cp6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new vqf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new nsf[i];
            case 25:
                return new osf[i];
            case 26:
                return new hsf[i];
            case 27:
                return new vuf[i];
            case 28:
                return new hvf[i];
            default:
                return new jvf[i];
        }
    }
}
