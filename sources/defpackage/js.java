package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
public final class js extends c4 {
    public static final Parcelable.Creator<js> CREATOR = new htd((byte) 27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean n;
    public final Boolean r;

    public js(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = str3;
        this.e = uri;
        this.f = str4;
        this.h = str5;
        this.n = bool;
        this.r = bool2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof js) {
                js jsVar = (js) obj;
                if (re1.d(this.a, jsVar.a) && re1.d(this.b, jsVar.b) && re1.d(this.c, jsVar.c) && re1.d(this.d, jsVar.d) && re1.d(this.e, jsVar.e) && re1.d(this.f, jsVar.f) && re1.d(this.h, jsVar.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f});
    }

    public final String toString() {
        int size;
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        String valueOf = String.valueOf(this.e);
        StringBuilder m = wub.m("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        m.append(size);
        m.append(", senderAppIdentifier: ");
        m.append(this.d);
        m.append(", senderAppLaunchUrl: ");
        wx6.v(m, valueOf, ", iconUrl: ", this.f, ", type: ");
        m.append(this.h);
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        q6f.l(parcel, 6, this.d);
        q6f.k(parcel, 7, this.e, i);
        q6f.l(parcel, 8, this.f);
        q6f.l(parcel, 9, this.h);
        q6f.a(parcel, 10, this.n);
        q6f.a(parcel, 11, this.r);
        q6f.s(parcel, r);
    }
}
