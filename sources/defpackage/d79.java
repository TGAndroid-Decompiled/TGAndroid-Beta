package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class d79 extends c4 {
    public static final Parcelable.Creator<d79> CREATOR = new qkd((byte) 23);
    public final g79 a;
    public final j79 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final n60 h;
    public final Integer n;
    public final m4c r;
    public final nz s;
    public final g60 w;
    public final String x;
    public final ResultReceiver y;

    public d79(g79 g79Var, j79 j79Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, n60 n60Var, Integer num, m4c m4cVar, String str, g60 g60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                d79 b = b(new JSONObject(str2));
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
        n7f.h(g79Var);
        this.a = g79Var;
        n7f.h(j79Var);
        this.b = j79Var;
        n7f.h(bArr);
        this.c = bArr;
        n7f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = n60Var;
        this.n = num;
        this.r = m4cVar;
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

    public static defpackage.d79 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d79.b(org.json.JSONObject):d79");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d79) {
            d79 d79Var = (d79) obj;
            ArrayList arrayList = d79Var.f;
            ArrayList arrayList2 = d79Var.d;
            if (l6f.a(this.a, d79Var.a) && l6f.a(this.b, d79Var.b) && Arrays.equals(this.c, d79Var.c) && l6f.a(this.e, d79Var.e)) {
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
                    if (l6f.a(this.h, d79Var.h) && l6f.a(this.n, d79Var.n) && l6f.a(this.r, d79Var.r) && l6f.a(this.s, d79Var.s) && l6f.a(this.w, d79Var.w) && l6f.a(this.x, d79Var.x)) {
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
        String b = w3e.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = n4c.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        g37.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 2, this.a, i);
        q9f.k(parcel, 3, this.b, i);
        q9f.c(parcel, 4, this.c);
        q9f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            q9f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        q9f.p(parcel, 7, this.f);
        q9f.k(parcel, 8, this.h, i);
        q9f.i(parcel, 9, this.n);
        q9f.k(parcel, 10, this.r, i);
        nz nzVar = this.s;
        if (nzVar == null) {
            str = null;
        } else {
            str = nzVar.a;
        }
        q9f.l(parcel, 11, str);
        q9f.k(parcel, 12, this.w, i);
        q9f.l(parcel, 13, this.x);
        q9f.k(parcel, 14, this.y, i);
        q9f.s(parcel, r);
    }

    public d79(String str) {
        try {
            d79 b = b(new JSONObject(str));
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
