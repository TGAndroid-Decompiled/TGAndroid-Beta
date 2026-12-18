package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class h7e extends c4 {
    public static final Parcelable.Creator<h7e> CREATOR = new k6e((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final q1e e;
    public final String f;
    public final Bundle h;

    public h7e(String str, String str2, String str3, String str4, q1e q1eVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = q1eVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = h7e.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
            return;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append((CharSequence) "expected a non-null reference", 0, 29);
        throw new RuntimeException(sb.toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActionImpl { { actionType: '");
        sb.append(this.a);
        sb.append("' } { objectName: '");
        sb.append(this.b);
        sb.append("' } { objectUrl: '");
        sb.append(this.c);
        sb.append("' } ");
        String str = this.d;
        if (str != null) {
            wz8.A("{ objectSameAs: '", str, "' } ", sb);
        }
        q1e q1eVar = this.e;
        if (q1eVar != null) {
            sb.append("{ metadata: '");
            sb.append(q1eVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            wz8.A("{ actionStatus: '", str2, "' } ", sb);
        }
        Bundle bundle = this.h;
        if (!bundle.isEmpty()) {
            sb.append("{ ");
            sb.append(bundle);
            sb.append(" } ");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.l(parcel, 2, this.b);
        hkf.l(parcel, 3, this.c);
        hkf.l(parcel, 4, this.d);
        hkf.k(parcel, 5, this.e, i);
        hkf.l(parcel, 6, this.f);
        hkf.b(parcel, 7, this.h);
        hkf.s(parcel, r);
    }
}
