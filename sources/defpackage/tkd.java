package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tkd extends c4 {
    public static final Parcelable.Creator<tkd> CREATOR = new jid((byte) 19);
    public final doe a;
    public final doe b;
    public final doe c;
    public final int d;

    public tkd(doe doeVar, doe doeVar2, doe doeVar3, int i) {
        this.a = doeVar;
        this.b = doeVar2;
        this.c = doeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tkd) {
            tkd tkdVar = (tkd) obj;
            if (d4f.a(this.a, tkdVar.a) && d4f.a(this.b, tkdVar.b) && d4f.a(this.c, tkdVar.c) && this.d == tkdVar.d) {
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
        doe doeVar = this.a;
        if (doeVar == null) {
            p = null;
        } else {
            p = doeVar.p();
        }
        String b = q1e.b(p);
        doe doeVar2 = this.b;
        if (doeVar2 == null) {
            p2 = null;
        } else {
            p2 = doeVar2.p();
        }
        String b2 = q1e.b(p2);
        doe doeVar3 = this.c;
        if (doeVar3 != null) {
            bArr = doeVar3.p();
        }
        String b3 = q1e.b(bArr);
        StringBuilder l = gwb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return gp9.l(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = i7f.r(parcel, 20293);
        byte[] bArr = null;
        doe doeVar = this.a;
        if (doeVar == null) {
            p = null;
        } else {
            p = doeVar.p();
        }
        i7f.c(parcel, 1, p);
        doe doeVar2 = this.b;
        if (doeVar2 == null) {
            p2 = null;
        } else {
            p2 = doeVar2.p();
        }
        i7f.c(parcel, 2, p2);
        doe doeVar3 = this.c;
        if (doeVar3 != null) {
            bArr = doeVar3.p();
        }
        i7f.c(parcel, 3, bArr);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        i7f.s(parcel, r);
    }
}
