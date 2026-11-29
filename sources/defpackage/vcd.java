package defpackage;

import android.os.Parcelable;
public final class vcd implements Parcelable.Creator {
    public final byte a;

    public vcd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vcd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new nf0[i];
            case 1:
                return new dl2[i];
            case 2:
                return new cu2[i];
            case 3:
                return new of6[i];
            case 4:
                return new c48[i];
            case 5:
                return new uq7[i];
            case 6:
                return new aqf[i];
            case 7:
                return new vpf[i];
            case 8:
                return new pf6[i];
            case 9:
                return new d48[i];
            case 10:
                return new odd[i];
            case 11:
                return new pdd[i];
            case 12:
                return new xdd[i];
            case 13:
                return new k58[i];
            case 14:
                return new bed[i];
            case 15:
                return new l58[i];
            case 16:
                return new z25[i];
            case 17:
                return new up9[i];
            case 18:
                return new ued[i];
            case 19:
                return new ffd[i];
            case 20:
                return new nfd[i];
            case 21:
                return new yfd[i];
            case 22:
                return new zma[i];
            case 23:
                return new k09[i];
            case 24:
                return new i09[i];
            case 25:
                return new n5c[i];
            case 26:
                return new rgd[i];
            case 27:
                return new l09[i];
            case 28:
                return new m09[i];
            default:
                return new n09[i];
        }
    }
}
