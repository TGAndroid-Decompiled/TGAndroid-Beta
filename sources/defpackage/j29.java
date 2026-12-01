package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j29 extends c4 {
    public static final Parcelable.Creator<j29> CREATOR = new bfd((byte) 24);
    public final String a;
    public final String b;
    public final vke c;
    public final l50 d;
    public final k50 e;
    public final m50 f;
    public final i50 h;
    public final String n;

    public j29(String str, String str2, byte[] bArr, l50 l50Var, k50 k50Var, m50 m50Var, i50 i50Var, String str3) {
        vke o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = vke.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((l50Var != null && k50Var == null && m50Var == null) || ((l50Var == null && k50Var != null && m50Var == null) || (l50Var == null && k50Var == null && m50Var != null))) {
            z = true;
        } else {
            z = false;
        }
        t1f.a("Must provide a response object.", z);
        if (m50Var != null || (str != null && o != null)) {
            z2 = true;
        }
        t1f.a("Must provide id and rawId if not an error response.", z2);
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
        if (obj instanceof j29) {
            j29 j29Var = (j29) obj;
            if (o0f.a(this.a, j29Var.a) && o0f.a(this.b, j29Var.b) && o0f.a(this.c, j29Var.c) && o0f.a(this.d, j29Var.d) && o0f.a(this.e, j29Var.e) && o0f.a(this.f, j29Var.f) && o0f.a(this.h, j29Var.h) && o0f.a(this.n, j29Var.n)) {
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
        vke vkeVar = this.c;
        if (vkeVar == null) {
            p = null;
        } else {
            p = vkeVar.p();
        }
        String b = hyd.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder m = ksb.m("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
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
        sse sseVar = (sse) dse.b.a.a;
        sse.a.a();
        throw null;
    }
}
