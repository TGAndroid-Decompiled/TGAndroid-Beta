package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class and extends c4 {
    public static final Parcelable.Creator<and> CREATOR = new qkd((byte) 19);
    public final kqe a;
    public final kqe b;
    public final kqe c;
    public final int d;

    public and(kqe kqeVar, kqe kqeVar2, kqe kqeVar3, int i) {
        this.a = kqeVar;
        this.b = kqeVar2;
        this.c = kqeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof and) {
            and andVar = (and) obj;
            if (l6f.a(this.a, andVar.a) && l6f.a(this.b, andVar.b) && l6f.a(this.c, andVar.c) && this.d == andVar.d) {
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
        kqe kqeVar = this.a;
        if (kqeVar == null) {
            p = null;
        } else {
            p = kqeVar.p();
        }
        String b = w3e.b(p);
        kqe kqeVar2 = this.b;
        if (kqeVar2 == null) {
            p2 = null;
        } else {
            p2 = kqeVar2.p();
        }
        String b2 = w3e.b(p2);
        kqe kqeVar3 = this.c;
        if (kqeVar3 != null) {
            bArr = kqeVar3.p();
        }
        String b3 = w3e.b(bArr);
        StringBuilder l = n4c.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return ss9.k(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = q9f.r(parcel, 20293);
        byte[] bArr = null;
        kqe kqeVar = this.a;
        if (kqeVar == null) {
            p = null;
        } else {
            p = kqeVar.p();
        }
        q9f.c(parcel, 1, p);
        kqe kqeVar2 = this.b;
        if (kqeVar2 == null) {
            p2 = null;
        } else {
            p2 = kqeVar2.p();
        }
        q9f.c(parcel, 2, p2);
        kqe kqeVar3 = this.c;
        if (kqeVar3 != null) {
            bArr = kqeVar3.p();
        }
        q9f.c(parcel, 3, bArr);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q9f.s(parcel, r);
    }
}
