package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class bld extends c4 {
    public static final Parcelable.Creator<bld> CREATOR = new rid((byte) 19);
    public final loe a;
    public final loe b;
    public final loe c;
    public final int d;

    public bld(loe loeVar, loe loeVar2, loe loeVar3, int i) {
        this.a = loeVar;
        this.b = loeVar2;
        this.c = loeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bld) {
            bld bldVar = (bld) obj;
            if (m4f.a(this.a, bldVar.a) && m4f.a(this.b, bldVar.b) && m4f.a(this.c, bldVar.c) && this.d == bldVar.d) {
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
        loe loeVar = this.a;
        if (loeVar == null) {
            p = null;
        } else {
            p = loeVar.p();
        }
        String b = x1e.b(p);
        loe loeVar2 = this.b;
        if (loeVar2 == null) {
            p2 = null;
        } else {
            p2 = loeVar2.p();
        }
        String b2 = x1e.b(p2);
        loe loeVar3 = this.c;
        if (loeVar3 != null) {
            bArr = loeVar3.p();
        }
        String b3 = x1e.b(bArr);
        StringBuilder l = kwb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return op9.l(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = r7f.r(parcel, 20293);
        byte[] bArr = null;
        loe loeVar = this.a;
        if (loeVar == null) {
            p = null;
        } else {
            p = loeVar.p();
        }
        r7f.c(parcel, 1, p);
        loe loeVar2 = this.b;
        if (loeVar2 == null) {
            p2 = null;
        } else {
            p2 = loeVar2.p();
        }
        r7f.c(parcel, 2, p2);
        loe loeVar3 = this.c;
        if (loeVar3 != null) {
            bArr = loeVar3.p();
        }
        r7f.c(parcel, 3, bArr);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        r7f.s(parcel, r);
    }
}
