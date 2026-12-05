package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ckd extends c4 {
    public static final Parcelable.Creator<ckd> CREATOR = new shd((byte) 19);
    public final mne a;
    public final mne b;
    public final mne c;
    public final int d;

    public ckd(mne mneVar, mne mneVar2, mne mneVar3, int i) {
        this.a = mneVar;
        this.b = mneVar2;
        this.c = mneVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ckd) {
            ckd ckdVar = (ckd) obj;
            if (k3f.a(this.a, ckdVar.a) && k3f.a(this.b, ckdVar.b) && k3f.a(this.c, ckdVar.c) && this.d == ckdVar.d) {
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
        mne mneVar = this.a;
        if (mneVar == null) {
            p = null;
        } else {
            p = mneVar.p();
        }
        String b = a1e.b(p);
        mne mneVar2 = this.b;
        if (mneVar2 == null) {
            p2 = null;
        } else {
            p2 = mneVar2.p();
        }
        String b2 = a1e.b(p2);
        mne mneVar3 = this.c;
        if (mneVar3 != null) {
            bArr = mneVar3.p();
        }
        String b3 = a1e.b(bArr);
        StringBuilder m = wub.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return io9.k(m, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = q6f.r(parcel, 20293);
        byte[] bArr = null;
        mne mneVar = this.a;
        if (mneVar == null) {
            p = null;
        } else {
            p = mneVar.p();
        }
        q6f.c(parcel, 1, p);
        mne mneVar2 = this.b;
        if (mneVar2 == null) {
            p2 = null;
        } else {
            p2 = mneVar2.p();
        }
        q6f.c(parcel, 2, p2);
        mne mneVar3 = this.c;
        if (mneVar3 != null) {
            bArr = mneVar3.p();
        }
        q6f.c(parcel, 3, bArr);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q6f.s(parcel, r);
    }
}
