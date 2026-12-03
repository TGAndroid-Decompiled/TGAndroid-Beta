package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class g39 extends c4 {
    public static final Parcelable.Creator<g39> CREATOR = new dgd((byte) 23);
    public final j39 a;
    public final m39 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final c60 h;
    public final Integer n;
    public final yzb r;
    public final dz s;
    public final v50 w;
    public final String x;
    public final ResultReceiver y;

    public g39(j39 j39Var, m39 m39Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, c60 c60Var, Integer num, yzb yzbVar, String str, v50 v50Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                g39 b = b(new JSONObject(str2));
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
        u2f.h(j39Var);
        this.a = j39Var;
        u2f.h(m39Var);
        this.b = m39Var;
        u2f.h(bArr);
        this.c = bArr;
        u2f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = c60Var;
        this.n = num;
        this.r = yzbVar;
        if (str != null) {
            try {
                this.s = dz.a(str);
            } catch (cz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = v50Var;
        this.x = null;
    }

    public static defpackage.g39 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g39.b(org.json.JSONObject):g39");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g39) {
            g39 g39Var = (g39) obj;
            ArrayList arrayList = g39Var.f;
            ArrayList arrayList2 = g39Var.d;
            if (p1f.a(this.a, g39Var.a) && p1f.a(this.b, g39Var.b) && Arrays.equals(this.c, g39Var.c) && p1f.a(this.e, g39Var.e)) {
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
                    if (p1f.a(this.h, g39Var.h) && p1f.a(this.n, g39Var.n) && p1f.a(this.r, g39Var.r) && p1f.a(this.s, g39Var.s) && p1f.a(this.w, g39Var.w) && p1f.a(this.x, g39Var.x)) {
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
        String b = kzd.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = zzb.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        x07.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        v4f.k(parcel, 3, this.b, i);
        v4f.c(parcel, 4, this.c);
        v4f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            v4f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        v4f.p(parcel, 7, this.f);
        v4f.k(parcel, 8, this.h, i);
        v4f.i(parcel, 9, this.n);
        v4f.k(parcel, 10, this.r, i);
        dz dzVar = this.s;
        if (dzVar == null) {
            str = null;
        } else {
            str = dzVar.a;
        }
        v4f.l(parcel, 11, str);
        v4f.k(parcel, 12, this.w, i);
        v4f.l(parcel, 13, this.x);
        v4f.k(parcel, 14, this.y, i);
        v4f.s(parcel, r);
    }

    public g39(String str) {
        try {
            g39 b = b(new JSONObject(str));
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
