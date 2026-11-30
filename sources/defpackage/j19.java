package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j19 extends c4 {
    public static final Parcelable.Creator<j19> CREATOR = new bed((byte) 24);
    public final String a;
    public final String b;
    public final wje c;
    public final b50 d;
    public final a50 e;
    public final c50 f;
    public final y40 h;
    public final String n;

    public j19(String str, String str2, byte[] bArr, b50 b50Var, a50 a50Var, c50 c50Var, y40 y40Var, String str3) {
        wje o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = wje.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((b50Var != null && a50Var == null && c50Var == null) || ((b50Var == null && a50Var != null && c50Var == null) || (b50Var == null && a50Var == null && c50Var != null))) {
            z = true;
        } else {
            z = false;
        }
        r0f.a("Must provide a response object.", z);
        if (c50Var != null || (str != null && o != null)) {
            z2 = true;
        }
        r0f.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = b50Var;
        this.e = a50Var;
        this.f = c50Var;
        this.h = y40Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j19) {
            j19 j19Var = (j19) obj;
            if (nze.a(this.a, j19Var.a) && nze.a(this.b, j19Var.b) && nze.a(this.c, j19Var.c) && nze.a(this.d, j19Var.d) && nze.a(this.e, j19Var.e) && nze.a(this.f, j19Var.f) && nze.a(this.h, j19Var.h) && nze.a(this.n, j19Var.n)) {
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
        wje wjeVar = this.c;
        if (wjeVar == null) {
            p = null;
        } else {
            p = wjeVar.p();
        }
        String b = hxd.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder m = irb.m("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        uv6.v(m, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        uv6.v(m, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        m.append(valueOf4);
        m.append(", \n authenticatorAttachment='");
        m.append(this.n);
        m.append("'}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        tre treVar = (tre) ere.b.a.a;
        tre.a.a();
        throw null;
    }
}
