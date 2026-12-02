package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class oid extends c4 {
    public static final Parcelable.Creator<oid> CREATOR = new egd((byte) 19);
    public final yle a;
    public final yle b;
    public final yle c;
    public final int d;

    public oid(yle yleVar, yle yleVar2, yle yleVar3, int i) {
        this.a = yleVar;
        this.b = yleVar2;
        this.c = yleVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oid) {
            oid oidVar = (oid) obj;
            if (q1f.a(this.a, oidVar.a) && q1f.a(this.b, oidVar.b) && q1f.a(this.c, oidVar.c) && this.d == oidVar.d) {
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
        yle yleVar = this.a;
        if (yleVar == null) {
            p = null;
        } else {
            p = yleVar.p();
        }
        String b = lzd.b(p);
        yle yleVar2 = this.b;
        if (yleVar2 == null) {
            p2 = null;
        } else {
            p2 = yleVar2.p();
        }
        String b2 = lzd.b(p2);
        yle yleVar3 = this.c;
        if (yleVar3 != null) {
            bArr = yleVar3.p();
        }
        String b3 = lzd.b(bArr);
        StringBuilder l = utb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return dn9.l(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = w4f.r(parcel, 20293);
        byte[] bArr = null;
        yle yleVar = this.a;
        if (yleVar == null) {
            p = null;
        } else {
            p = yleVar.p();
        }
        w4f.c(parcel, 1, p);
        yle yleVar2 = this.b;
        if (yleVar2 == null) {
            p2 = null;
        } else {
            p2 = yleVar2.p();
        }
        w4f.c(parcel, 2, p2);
        yle yleVar3 = this.c;
        if (yleVar3 != null) {
            bArr = yleVar3.p();
        }
        w4f.c(parcel, 3, bArr);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        w4f.s(parcel, r);
    }
}
