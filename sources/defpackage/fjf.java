package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fjf extends c4 {
    public static final Parcelable.Creator<fjf> CREATOR = new zgf((byte) 19);
    public final kmg a;
    public final kmg b;
    public final kmg c;
    public final int d;

    public fjf(kmg kmgVar, kmg kmgVar2, kmg kmgVar3, int i) {
        this.a = kmgVar;
        this.b = kmgVar2;
        this.c = kmgVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fjf) {
            fjf fjfVar = (fjf) obj;
            if (a3h.a(this.a, fjfVar.a) && a3h.a(this.b, fjfVar.b) && a3h.a(this.c, fjfVar.c) && this.d == fjfVar.d) {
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
        kmg kmgVar = this.a;
        if (kmgVar == null) {
            p = null;
        } else {
            p = kmgVar.p();
        }
        String b = o0g.b(p);
        kmg kmgVar2 = this.b;
        if (kmgVar2 == null) {
            p2 = null;
        } else {
            p2 = kmgVar2.p();
        }
        String b2 = o0g.b(p2);
        kmg kmgVar3 = this.c;
        if (kmgVar3 != null) {
            bArr = kmgVar3.p();
        }
        String b3 = o0g.b(bArr);
        StringBuilder m = ayb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return ayb.j(m, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = g6h.r(parcel, 20293);
        byte[] bArr = null;
        kmg kmgVar = this.a;
        if (kmgVar == null) {
            p = null;
        } else {
            p = kmgVar.p();
        }
        g6h.c(parcel, 1, p);
        kmg kmgVar2 = this.b;
        if (kmgVar2 == null) {
            p2 = null;
        } else {
            p2 = kmgVar2.p();
        }
        g6h.c(parcel, 2, p2);
        kmg kmgVar3 = this.c;
        if (kmgVar3 != null) {
            bArr = kmgVar3.p();
        }
        g6h.c(parcel, 3, bArr);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        g6h.s(parcel, r);
    }
}
