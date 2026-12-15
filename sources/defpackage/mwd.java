package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class mwd extends c4 {
    public static final Parcelable.Creator<mwd> CREATOR = new pvd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final uqd e;
    public final String f;
    public final Bundle h;

    public mwd(String str, String str2, String str3, String str4, uqd uqdVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uqdVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = mwd.class.getClassLoader();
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
            zs8.A("{ objectSameAs: '", str, "' } ", sb);
        }
        uqd uqdVar = this.e;
        if (uqdVar != null) {
            sb.append("{ metadata: '");
            sb.append(uqdVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            zs8.A("{ actionStatus: '", str2, "' } ", sb);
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
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.l(parcel, 2, this.b);
        c9f.l(parcel, 3, this.c);
        c9f.l(parcel, 4, this.d);
        c9f.k(parcel, 5, this.e, i);
        c9f.l(parcel, 6, this.f);
        c9f.b(parcel, 7, this.h);
        c9f.s(parcel, r);
    }
}
