package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class b79 extends c4 {
    public static final Parcelable.Creator<b79> CREATOR = new okd((byte) 23);
    public final e79 a;
    public final h79 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final n60 h;
    public final Integer n;
    public final k4c r;
    public final nz s;
    public final g60 w;
    public final String x;
    public final ResultReceiver y;

    public b79(e79 e79Var, h79 h79Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, n60 n60Var, Integer num, k4c k4cVar, String str, g60 g60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                b79 b = b(new JSONObject(str2));
                this.a = b.a;
                this.b = b.b;
                this.c = b.c;
                this.d = b.d;
                this.e = b.e;
                this.f = b.f;
                this.h = b.h;
                this.n = b.n;
                this.r = b.r;
                this.s = b.s;
                this.w = b.w;
                this.x = str2;
                return;
            } catch (JSONException e) {
                throw new IllegalArgumentException(e);
            }
        }
        l7f.h(e79Var);
        this.a = e79Var;
        l7f.h(h79Var);
        this.b = h79Var;
        l7f.h(bArr);
        this.c = bArr;
        l7f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = n60Var;
        this.n = num;
        this.r = k4cVar;
        if (str != null) {
            try {
                this.s = nz.a(str);
            } catch (mz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = g60Var;
        this.x = null;
    }

    public static defpackage.b79 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b79.b(org.json.JSONObject):b79");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b79) {
            b79 b79Var = (b79) obj;
            ArrayList arrayList = b79Var.f;
            ArrayList arrayList2 = b79Var.d;
            if (j6f.a(this.a, b79Var.a) && j6f.a(this.b, b79Var.b) && Arrays.equals(this.c, b79Var.c) && j6f.a(this.e, b79Var.e)) {
                ArrayList arrayList3 = this.d;
                if (arrayList3.containsAll(arrayList2) && arrayList2.containsAll(arrayList3)) {
                    ArrayList arrayList4 = this.f;
                    if (arrayList4 == null) {
                        if (arrayList != null) {
                            return false;
                        }
                    } else if (arrayList == null || !arrayList4.containsAll(arrayList) || !arrayList.containsAll(arrayList4)) {
                        return false;
                    }
                    if (j6f.a(this.h, b79Var.h) && j6f.a(this.n, b79Var.n) && j6f.a(this.r, b79Var.r) && j6f.a(this.s, b79Var.s) && j6f.a(this.w, b79Var.w) && j6f.a(this.x, b79Var.x)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = u3e.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = l4c.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        e37.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        l.append(this.e);
        l.append(", \n excludeList=");
        l.append(valueOf4);
        l.append(", \n authenticatorSelection=");
        l.append(valueOf5);
        l.append(", \n requestId=");
        l.append(this.n);
        l.append(", \n tokenBinding=");
        l.append(valueOf6);
        l.append(", \n attestationConveyancePreference=");
        l.append(valueOf7);
        l.append(", \n authenticationExtensions=");
        l.append(valueOf8);
        l.append("}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 2, this.a, i);
        o9f.k(parcel, 3, this.b, i);
        o9f.c(parcel, 4, this.c);
        o9f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            o9f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        o9f.p(parcel, 7, this.f);
        o9f.k(parcel, 8, this.h, i);
        o9f.i(parcel, 9, this.n);
        o9f.k(parcel, 10, this.r, i);
        nz nzVar = this.s;
        if (nzVar == null) {
            str = null;
        } else {
            str = nzVar.a;
        }
        o9f.l(parcel, 11, str);
        o9f.k(parcel, 12, this.w, i);
        o9f.l(parcel, 13, this.x);
        o9f.k(parcel, 14, this.y, i);
        o9f.s(parcel, r);
    }

    public b79(String str) {
        try {
            b79 b = b(new JSONObject(str));
            this.a = b.a;
            this.b = b.b;
            this.c = b.c;
            this.d = b.d;
            this.e = b.e;
            this.f = b.f;
            this.h = b.h;
            this.n = b.n;
            this.r = b.r;
            this.s = b.s;
            this.w = b.w;
            this.x = str;
        } catch (JSONException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
