package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n29 extends c4 {
    public static final Parcelable.Creator<n29> CREATOR = new ffd((byte) 24);
    public final String a;
    public final String b;
    public final zke c;
    public final l50 d;
    public final k50 e;
    public final m50 f;
    public final i50 h;
    public final String n;

    public n29(String str, String str2, byte[] bArr, l50 l50Var, k50 k50Var, m50 m50Var, i50 i50Var, String str3) {
        zke o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = zke.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((l50Var != null && k50Var == null && m50Var == null) || ((l50Var == null && k50Var != null && m50Var == null) || (l50Var == null && k50Var == null && m50Var != null))) {
            z = true;
        } else {
            z = false;
        }
        x1f.a("Must provide a response object.", z);
        if (m50Var != null || (str != null && o != null)) {
            z2 = true;
        }
        x1f.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = l50Var;
        this.e = k50Var;
        this.f = m50Var;
        this.h = i50Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n29) {
            n29 n29Var = (n29) obj;
            if (s0f.a(this.a, n29Var.a) && s0f.a(this.b, n29Var.b) && s0f.a(this.c, n29Var.c) && s0f.a(this.d, n29Var.d) && s0f.a(this.e, n29Var.e) && s0f.a(this.f, n29Var.f) && s0f.a(this.h, n29Var.h) && s0f.a(this.n, n29Var.n)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        byte[] p;
        zke zkeVar = this.c;
        if (zkeVar == null) {
            p = null;
        } else {
            p = zkeVar.p();
        }
        String b = lyd.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder m = psb.m("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        rw6.v(m, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        rw6.v(m, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        m.append(valueOf4);
        m.append(", \n authenticatorAttachment='");
        m.append(this.n);
        m.append("'}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        wse wseVar = (wse) hse.b.a.a;
        wse.a.a();
        throw null;
    }
}
