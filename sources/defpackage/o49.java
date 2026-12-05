package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class o49 extends c4 {
    public static final Parcelable.Creator<o49> CREATOR = new shd((byte) 23);
    public final r49 a;
    public final u49 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final c60 h;
    public final Integer n;
    public final o1c r;
    public final dz s;
    public final v50 w;
    public final String x;
    public final ResultReceiver y;

    public o49(r49 r49Var, u49 u49Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, c60 c60Var, Integer num, o1c o1cVar, String str, v50 v50Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                o49 b = b(new JSONObject(str2));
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
        n4f.h(r49Var);
        this.a = r49Var;
        n4f.h(u49Var);
        this.b = u49Var;
        n4f.h(bArr);
        this.c = bArr;
        n4f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = c60Var;
        this.n = num;
        this.r = o1cVar;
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

    public static defpackage.o49 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o49.b(org.json.JSONObject):o49");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o49) {
            o49 o49Var = (o49) obj;
            ArrayList arrayList = o49Var.f;
            ArrayList arrayList2 = o49Var.d;
            if (k3f.a(this.a, o49Var.a) && k3f.a(this.b, o49Var.b) && Arrays.equals(this.c, o49Var.c) && k3f.a(this.e, o49Var.e)) {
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
                    if (k3f.a(this.h, o49Var.h) && k3f.a(this.n, o49Var.n) && k3f.a(this.r, o49Var.r) && k3f.a(this.s, o49Var.s) && k3f.a(this.w, o49Var.w) && k3f.a(this.x, o49Var.x)) {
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
        String b = a1e.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder m = wub.m("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        wx6.v(m, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        m.append(this.e);
        m.append(", \n excludeList=");
        m.append(valueOf4);
        m.append(", \n authenticatorSelection=");
        m.append(valueOf5);
        m.append(", \n requestId=");
        m.append(this.n);
        m.append(", \n tokenBinding=");
        m.append(valueOf6);
        m.append(", \n attestationConveyancePreference=");
        m.append(valueOf7);
        m.append(", \n authenticationExtensions=");
        m.append(valueOf8);
        m.append("}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.k(parcel, 3, this.b, i);
        q6f.c(parcel, 4, this.c);
        q6f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            q6f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        q6f.p(parcel, 7, this.f);
        q6f.k(parcel, 8, this.h, i);
        q6f.i(parcel, 9, this.n);
        q6f.k(parcel, 10, this.r, i);
        dz dzVar = this.s;
        if (dzVar == null) {
            str = null;
        } else {
            str = dzVar.a;
        }
        q6f.l(parcel, 11, str);
        q6f.k(parcel, 12, this.w, i);
        q6f.l(parcel, 13, this.x);
        q6f.k(parcel, 14, this.y, i);
        q6f.s(parcel, r);
    }

    public o49(String str) {
        try {
            o49 b = b(new JSONObject(str));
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
