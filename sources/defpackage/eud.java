package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class eud extends c4 {
    public static final Parcelable.Creator<eud> CREATOR = new htd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final lod e;
    public final String f;
    public final Bundle h;

    public eud(String str, String str2, String str3, String str4, lod lodVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = lodVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = eud.class.getClassLoader();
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
            xq8.z("{ objectSameAs: '", str, "' } ", sb);
        }
        lod lodVar = this.e;
        if (lodVar != null) {
            sb.append("{ metadata: '");
            sb.append(lodVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            xq8.z("{ actionStatus: '", str2, "' } ", sb);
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
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.l(parcel, 2, this.b);
        q6f.l(parcel, 3, this.c);
        q6f.l(parcel, 4, this.d);
        q6f.k(parcel, 5, this.e, i);
        q6f.l(parcel, 6, this.f);
        q6f.b(parcel, 7, this.h);
        q6f.s(parcel, r);
    }
}
