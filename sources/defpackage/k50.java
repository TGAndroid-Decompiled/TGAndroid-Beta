package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class k50 extends n50 {
    public static final Parcelable.Creator<k50> CREATOR = new zre((byte) 12);
    public final yke a;
    public final yke b;
    public final yke c;
    public final yke d;
    public final yke e;

    public k50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        yke o;
        w1f.h(bArr);
        yke o2 = yke.o(bArr.length, bArr);
        w1f.h(bArr2);
        yke o3 = yke.o(bArr2.length, bArr2);
        w1f.h(bArr3);
        yke o4 = yke.o(bArr3.length, bArr3);
        w1f.h(bArr4);
        yke o5 = yke.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = yke.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", kyd.b(this.b.p()));
            jSONObject.put("authenticatorData", kyd.b(this.c.p()));
            jSONObject.put("signature", kyd.b(this.d.p()));
            yke ykeVar = this.e;
            if (ykeVar != null) {
                if (ykeVar == null) {
                    p = null;
                } else {
                    p = ykeVar.p();
                }
                jSONObject.put("userHandle", kyd.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            kic.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k50) {
            k50 k50Var = (k50) obj;
            if (r0f.a(this.a, k50Var.a) && r0f.a(this.b, k50Var.b) && r0f.a(this.c, k50Var.c) && r0f.a(this.d, k50Var.d) && r0f.a(this.e, k50Var.e)) {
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
        gs9 gs9Var = new gs9(getClass().getSimpleName(), (byte) 26);
        dhe dheVar = uhe.d;
        byte[] p2 = this.a.p();
        gs9Var.B(dheVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        gs9Var.B(dheVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        gs9Var.B(dheVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        gs9Var.B(dheVar.c(p5.length, p5), "signature");
        yke ykeVar = this.e;
        if (ykeVar == null) {
            p = null;
        } else {
            p = ykeVar.p();
        }
        if (p != null) {
            gs9Var.B(dheVar.c(p.length, p), "userHandle");
        }
        return gs9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = x3f.r(parcel, 20293);
        x3f.c(parcel, 2, this.a.p());
        x3f.c(parcel, 3, this.b.p());
        x3f.c(parcel, 4, this.c.p());
        x3f.c(parcel, 5, this.d.p());
        yke ykeVar = this.e;
        if (ykeVar == null) {
            p = null;
        } else {
            p = ykeVar.p();
        }
        x3f.c(parcel, 6, p);
        x3f.s(parcel, r);
    }
}
