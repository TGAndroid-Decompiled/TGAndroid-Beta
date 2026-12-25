package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class n8e extends c4 {
    public static final Parcelable.Creator<n8e> CREATOR = new q7e((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final v2e e;
    public final String f;
    public final Bundle h;

    public n8e(String str, String str2, String str3, String str4, v2e v2eVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = v2eVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = n8e.class.getClassLoader();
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
            k09.A("{ objectSameAs: '", str, "' } ", sb);
        }
        v2e v2eVar = this.e;
        if (v2eVar != null) {
            sb.append("{ metadata: '");
            sb.append(v2eVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            k09.A("{ actionStatus: '", str2, "' } ", sb);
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
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.l(parcel, 2, this.b);
        nlf.l(parcel, 3, this.c);
        nlf.l(parcel, 4, this.d);
        nlf.k(parcel, 5, this.e, i);
        nlf.l(parcel, 6, this.f);
        nlf.b(parcel, 7, this.h);
        nlf.s(parcel, r);
    }
}
