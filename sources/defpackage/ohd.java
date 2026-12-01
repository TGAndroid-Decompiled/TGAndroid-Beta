package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ohd extends c4 {
    public static final Parcelable.Creator<ohd> CREATOR = new efd((byte) 19);
    public final yke a;
    public final yke b;
    public final yke c;
    public final int d;

    public ohd(yke ykeVar, yke ykeVar2, yke ykeVar3, int i) {
        this.a = ykeVar;
        this.b = ykeVar2;
        this.c = ykeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ohd) {
            ohd ohdVar = (ohd) obj;
            if (r0f.a(this.a, ohdVar.a) && r0f.a(this.b, ohdVar.b) && r0f.a(this.c, ohdVar.c) && this.d == ohdVar.d) {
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
        yke ykeVar = this.a;
        if (ykeVar == null) {
            p = null;
        } else {
            p = ykeVar.p();
        }
        String b = kyd.b(p);
        yke ykeVar2 = this.b;
        if (ykeVar2 == null) {
            p2 = null;
        } else {
            p2 = ykeVar2.p();
        }
        String b2 = kyd.b(p2);
        yke ykeVar3 = this.c;
        if (ykeVar3 != null) {
            bArr = ykeVar3.p();
        }
        String b3 = kyd.b(bArr);
        StringBuilder m = nsb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return mm9.k(m, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = x3f.r(parcel, 20293);
        byte[] bArr = null;
        yke ykeVar = this.a;
        if (ykeVar == null) {
            p = null;
        } else {
            p = ykeVar.p();
        }
        x3f.c(parcel, 1, p);
        yke ykeVar2 = this.b;
        if (ykeVar2 == null) {
            p2 = null;
        } else {
            p2 = ykeVar2.p();
        }
        x3f.c(parcel, 2, p2);
        yke ykeVar3 = this.c;
        if (ykeVar3 != null) {
            bArr = ykeVar3.p();
        }
        x3f.c(parcel, 3, bArr);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        x3f.s(parcel, r);
    }
}
