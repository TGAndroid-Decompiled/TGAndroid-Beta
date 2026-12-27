package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class if9 extends c4 {
    public static final Parcelable.Creator<if9> CREATOR = new zgf((byte) 24);
    public final String a;
    public final String b;
    public final kmg c;
    public final t70 d;
    public final s70 e;
    public final u70 f;
    public final q70 h;
    public final String n;

    public if9(String str, String str2, byte[] bArr, t70 t70Var, s70 s70Var, u70 u70Var, q70 q70Var, String str3) {
        kmg o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = kmg.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((t70Var != null && s70Var == null && u70Var == null) || ((t70Var == null && s70Var != null && u70Var == null) || (t70Var == null && s70Var == null && u70Var != null))) {
            z = true;
        } else {
            z = false;
        }
        g4h.a("Must provide a response object.", z);
        if (u70Var != null || (str != null && o != null)) {
            z2 = true;
        }
        g4h.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = t70Var;
        this.e = s70Var;
        this.f = u70Var;
        this.h = q70Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof if9) {
            if9 if9Var = (if9) obj;
            if (a3h.a(this.a, if9Var.a) && a3h.a(this.b, if9Var.b) && a3h.a(this.c, if9Var.c) && a3h.a(this.d, if9Var.d) && a3h.a(this.e, if9Var.e) && a3h.a(this.f, if9Var.f) && a3h.a(this.h, if9Var.h) && a3h.a(this.n, if9Var.n)) {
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
        kmg kmgVar = this.c;
        if (kmgVar == null) {
            p = null;
        } else {
            p = kmgVar.p();
        }
        String b = o0g.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder m = ayb.m("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        qz6.w(m, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        qz6.w(m, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        m.append(valueOf4);
        m.append(", \n authenticatorAttachment='");
        m.append(this.n);
        m.append("'}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        hug hugVar = (hug) stg.b.a.a;
        hug.a.a();
        throw null;
    }
}
