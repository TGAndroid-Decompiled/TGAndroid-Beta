package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class i60 extends l60 {
    public static final Parcelable.Creator<i60> CREATOR = new eve((byte) 12);
    public final doe a;
    public final doe b;
    public final doe c;
    public final doe d;
    public final doe e;

    public i60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        doe o;
        f5f.h(bArr);
        doe o2 = doe.o(bArr.length, bArr);
        f5f.h(bArr2);
        doe o3 = doe.o(bArr2.length, bArr2);
        f5f.h(bArr3);
        doe o4 = doe.o(bArr3.length, bArr3);
        f5f.h(bArr4);
        doe o5 = doe.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = doe.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", q1e.b(this.b.p()));
            jSONObject.put("authenticatorData", q1e.b(this.c.p()));
            jSONObject.put("signature", q1e.b(this.d.p()));
            doe doeVar = this.e;
            if (doeVar != null) {
                if (doeVar == null) {
                    p = null;
                } else {
                    p = doeVar.p();
                }
                jSONObject.put("userHandle", q1e.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            odc.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i60) {
            i60 i60Var = (i60) obj;
            if (d4f.a(this.a, i60Var.a) && d4f.a(this.b, i60Var.b) && d4f.a(this.c, i60Var.c) && d4f.a(this.d, i60Var.d) && d4f.a(this.e, i60Var.e)) {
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
        op9 op9Var = new op9(getClass().getSimpleName(), (byte) 27);
        ike ikeVar = zke.d;
        byte[] p2 = this.a.p();
        op9Var.B(ikeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        op9Var.B(ikeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        op9Var.B(ikeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        op9Var.B(ikeVar.c(p5.length, p5), "signature");
        doe doeVar = this.e;
        if (doeVar == null) {
            p = null;
        } else {
            p = doeVar.p();
        }
        if (p != null) {
            op9Var.B(ikeVar.c(p.length, p), "userHandle");
        }
        return op9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = i7f.r(parcel, 20293);
        i7f.c(parcel, 2, this.a.p());
        i7f.c(parcel, 3, this.b.p());
        i7f.c(parcel, 4, this.c.p());
        i7f.c(parcel, 5, this.d.p());
        doe doeVar = this.e;
        if (doeVar == null) {
            p = null;
        } else {
            p = doeVar.p();
        }
        i7f.c(parcel, 6, p);
        i7f.s(parcel, r);
    }
}
