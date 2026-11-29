package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ffd extends c4 {
    public static final Parcelable.Creator<ffd> CREATOR = new vcd((byte) 19);
    public final qie a;
    public final qie b;
    public final qie c;
    public final int d;

    public ffd(qie qieVar, qie qieVar2, qie qieVar3, int i) {
        this.a = qieVar;
        this.b = qieVar2;
        this.c = qieVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ffd) {
            ffd ffdVar = (ffd) obj;
            if (fye.a(this.a, ffdVar.a) && fye.a(this.b, ffdVar.b) && fye.a(this.c, ffdVar.c) && this.d == ffdVar.d) {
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
        qie qieVar = this.a;
        if (qieVar == null) {
            p = null;
        } else {
            p = qieVar.p();
        }
        String b = awd.b(p);
        qie qieVar2 = this.b;
        if (qieVar2 == null) {
            p2 = null;
        } else {
            p2 = qieVar2.p();
        }
        String b2 = awd.b(p2);
        qie qieVar3 = this.c;
        if (qieVar3 != null) {
            bArr = qieVar3.p();
        }
        String b3 = awd.b(bArr);
        StringBuilder l = yqb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return mk9.l(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = m1f.r(parcel, 20293);
        byte[] bArr = null;
        qie qieVar = this.a;
        if (qieVar == null) {
            p = null;
        } else {
            p = qieVar.p();
        }
        m1f.c(parcel, 1, p);
        qie qieVar2 = this.b;
        if (qieVar2 == null) {
            p2 = null;
        } else {
            p2 = qieVar2.p();
        }
        m1f.c(parcel, 2, p2);
        qie qieVar3 = this.c;
        if (qieVar3 != null) {
            bArr = qieVar3.p();
        }
        m1f.c(parcel, 3, bArr);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m1f.s(parcel, r);
    }
}
