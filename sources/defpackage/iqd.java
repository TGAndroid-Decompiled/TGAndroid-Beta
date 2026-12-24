package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class iqd extends c4 {
    public static final Parcelable.Creator<iqd> CREATOR = new ynd((byte) 19);
    public final ste a;
    public final ste b;
    public final ste c;
    public final int d;

    public iqd(ste steVar, ste steVar2, ste steVar3, int i) {
        this.a = steVar;
        this.b = steVar2;
        this.c = steVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iqd) {
            iqd iqdVar = (iqd) obj;
            if (o9f.a(this.a, iqdVar.a) && o9f.a(this.b, iqdVar.b) && o9f.a(this.c, iqdVar.c) && this.d == iqdVar.d) {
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
        ste steVar = this.a;
        if (steVar == null) {
            p = null;
        } else {
            p = steVar.p();
        }
        String b = e7e.b(p);
        ste steVar2 = this.b;
        if (steVar2 == null) {
            p2 = null;
        } else {
            p2 = steVar2.p();
        }
        String b2 = e7e.b(p2);
        ste steVar3 = this.c;
        if (steVar3 != null) {
            bArr = steVar3.p();
        }
        String b3 = e7e.b(bArr);
        StringBuilder l = m0c.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return nu9.l(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = ucf.r(parcel, 20293);
        byte[] bArr = null;
        ste steVar = this.a;
        if (steVar == null) {
            p = null;
        } else {
            p = steVar.p();
        }
        ucf.c(parcel, 1, p);
        ste steVar2 = this.b;
        if (steVar2 == null) {
            p2 = null;
        } else {
            p2 = steVar2.p();
        }
        ucf.c(parcel, 2, p2);
        ste steVar3 = this.c;
        if (steVar3 != null) {
            bArr = steVar3.p();
        }
        ucf.c(parcel, 3, bArr);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        ucf.s(parcel, r);
    }
}
