package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vkg extends e4 {
    public static final Parcelable.Creator<vkg> CREATOR = new pig((byte) 19);
    public final znh a;
    public final znh b;
    public final znh c;
    public final int d;

    public vkg(znh znhVar, znh znhVar2, znh znhVar3, int i) {
        this.a = znhVar;
        this.b = znhVar2;
        this.c = znhVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vkg) {
            vkg vkgVar = (vkg) obj;
            if (t5i.a(this.a, vkgVar.a) && t5i.a(this.b, vkgVar.b) && t5i.a(this.c, vkgVar.c) && this.d == vkgVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        byte[] p;
        byte[] p2;
        byte[] bArr = null;
        znh znhVar = this.a;
        if (znhVar == null) {
            p = null;
        } else {
            p = znhVar.p();
        }
        String b = u2h.b(p);
        znh znhVar2 = this.b;
        if (znhVar2 == null) {
            p2 = null;
        } else {
            p2 = znhVar2.p();
        }
        String b2 = u2h.b(p2);
        znh znhVar3 = this.c;
        if (znhVar3 != null) {
            bArr = znhVar3.p();
        }
        String b3 = u2h.b(bArr);
        StringBuilder o = loa.o("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        o.append(b3);
        o.append(", getPinUvAuthProtocol=");
        return loa.l(o, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = o8i.r(parcel, 20293);
        byte[] bArr = null;
        znh znhVar = this.a;
        if (znhVar == null) {
            p = null;
        } else {
            p = znhVar.p();
        }
        o8i.c(parcel, 1, p);
        znh znhVar2 = this.b;
        if (znhVar2 == null) {
            p2 = null;
        } else {
            p2 = znhVar2.p();
        }
        o8i.c(parcel, 2, p2);
        znh znhVar3 = this.c;
        if (znhVar3 != null) {
            bArr = znhVar3.p();
        }
        o8i.c(parcel, 3, bArr);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o8i.s(parcel, r);
    }
}
