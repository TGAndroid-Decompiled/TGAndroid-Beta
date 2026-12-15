package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class j60 extends m60 {
    public static final Parcelable.Creator<j60> CREATOR = new hxe((byte) 12);
    public final gqe a;
    public final gqe b;
    public final gqe c;
    public final gqe d;
    public final gqe e;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        gqe o;
        j7f.h(bArr);
        gqe o2 = gqe.o(bArr.length, bArr);
        j7f.h(bArr2);
        gqe o3 = gqe.o(bArr2.length, bArr2);
        j7f.h(bArr3);
        gqe o4 = gqe.o(bArr3.length, bArr3);
        j7f.h(bArr4);
        gqe o5 = gqe.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = gqe.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", s3e.b(this.b.p()));
            jSONObject.put("authenticatorData", s3e.b(this.c.p()));
            jSONObject.put("signature", s3e.b(this.d.p()));
            gqe gqeVar = this.e;
            if (gqeVar != null) {
                if (gqeVar == null) {
                    p = null;
                } else {
                    p = gqeVar.p();
                }
                jSONObject.put("userHandle", s3e.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            nfc.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j60) {
            j60 j60Var = (j60) obj;
            if (h6f.a(this.a, j60Var.a) && h6f.a(this.b, j60Var.b) && h6f.a(this.c, j60Var.c) && h6f.a(this.d, j60Var.d) && h6f.a(this.e, j60Var.e)) {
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
        bn9 bn9Var = new bn9(getClass().getSimpleName(), (byte) 28);
        lme lmeVar = cne.d;
        byte[] p2 = this.a.p();
        bn9Var.B(lmeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        bn9Var.B(lmeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        bn9Var.B(lmeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        bn9Var.B(lmeVar.c(p5.length, p5), "signature");
        gqe gqeVar = this.e;
        if (gqeVar == null) {
            p = null;
        } else {
            p = gqeVar.p();
        }
        if (p != null) {
            bn9Var.B(lmeVar.c(p.length, p), "userHandle");
        }
        return bn9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = m9f.r(parcel, 20293);
        m9f.c(parcel, 2, this.a.p());
        m9f.c(parcel, 3, this.b.p());
        m9f.c(parcel, 4, this.c.p());
        m9f.c(parcel, 5, this.d.p());
        gqe gqeVar = this.e;
        if (gqeVar == null) {
            p = null;
        } else {
            p = gqeVar.p();
        }
        m9f.c(parcel, 6, p);
        m9f.s(parcel, r);
    }
}
