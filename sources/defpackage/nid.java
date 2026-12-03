package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nid extends c4 {
    public static final Parcelable.Creator<nid> CREATOR = new dgd((byte) 19);
    public final xle a;
    public final xle b;
    public final xle c;
    public final int d;

    public nid(xle xleVar, xle xleVar2, xle xleVar3, int i) {
        this.a = xleVar;
        this.b = xleVar2;
        this.c = xleVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nid) {
            nid nidVar = (nid) obj;
            if (p1f.a(this.a, nidVar.a) && p1f.a(this.b, nidVar.b) && p1f.a(this.c, nidVar.c) && this.d == nidVar.d) {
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
        xle xleVar = this.a;
        if (xleVar == null) {
            p = null;
        } else {
            p = xleVar.p();
        }
        String b = kzd.b(p);
        xle xleVar2 = this.b;
        if (xleVar2 == null) {
            p2 = null;
        } else {
            p2 = xleVar2.p();
        }
        String b2 = kzd.b(p2);
        xle xleVar3 = this.c;
        if (xleVar3 != null) {
            bArr = xleVar3.p();
        }
        String b3 = kzd.b(bArr);
        StringBuilder l = ttb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return cn9.l(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = v4f.r(parcel, 20293);
        byte[] bArr = null;
        xle xleVar = this.a;
        if (xleVar == null) {
            p = null;
        } else {
            p = xleVar.p();
        }
        v4f.c(parcel, 1, p);
        xle xleVar2 = this.b;
        if (xleVar2 == null) {
            p2 = null;
        } else {
            p2 = xleVar2.p();
        }
        v4f.c(parcel, 2, p2);
        xle xleVar3 = this.c;
        if (xleVar3 != null) {
            bArr = xleVar3.p();
        }
        v4f.c(parcel, 3, bArr);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        v4f.s(parcel, r);
    }
}
