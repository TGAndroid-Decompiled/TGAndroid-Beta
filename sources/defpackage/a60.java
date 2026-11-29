package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class a60 extends d60 {
    public static final Parcelable.Creator<a60> CREATOR = new rpe((byte) 12);
    public final qie a;
    public final qie b;
    public final qie c;
    public final qie d;
    public final qie e;

    public a60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        qie o;
        hze.h(bArr);
        qie o2 = qie.o(bArr.length, bArr);
        hze.h(bArr2);
        qie o3 = qie.o(bArr2.length, bArr2);
        hze.h(bArr3);
        qie o4 = qie.o(bArr3.length, bArr3);
        hze.h(bArr4);
        qie o5 = qie.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = qie.o(bArr5.length, bArr5);
        }
        this.a = o2;
        this.b = o3;
        this.c = o4;
        this.d = o5;
        this.e = o;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", awd.b(this.b.p()));
            jSONObject.put("authenticatorData", awd.b(this.c.p()));
            jSONObject.put("signature", awd.b(this.d.p()));
            qie qieVar = this.e;
            if (qieVar != null) {
                if (qieVar == null) {
                    p = null;
                } else {
                    p = qieVar.p();
                }
                jSONObject.put("userHandle", awd.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            okb.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a60) {
            a60 a60Var = (a60) obj;
            if (fye.a(this.a, a60Var.a) && fye.a(this.b, a60Var.b) && fye.a(this.c, a60Var.c) && fye.a(this.d, a60Var.d) && fye.a(this.e, a60Var.e)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        byte[] p;
        gq9 gq9Var = new gq9(getClass().getSimpleName(), (byte) 26);
        uee ueeVar = mfe.d;
        byte[] p2 = this.a.p();
        gq9Var.B(ueeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        gq9Var.B(ueeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        gq9Var.B(ueeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        gq9Var.B(ueeVar.c(p5.length, p5), "signature");
        qie qieVar = this.e;
        if (qieVar == null) {
            p = null;
        } else {
            p = qieVar.p();
        }
        if (p != null) {
            gq9Var.B(ueeVar.c(p.length, p), "userHandle");
        }
        return gq9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = m1f.r(parcel, 20293);
        m1f.c(parcel, 2, this.a.p());
        m1f.c(parcel, 3, this.b.p());
        m1f.c(parcel, 4, this.c.p());
        m1f.c(parcel, 5, this.d.p());
        qie qieVar = this.e;
        if (qieVar == null) {
            p = null;
        } else {
            p = qieVar.p();
        }
        m1f.c(parcel, 6, p);
        m1f.s(parcel, r);
    }
}
