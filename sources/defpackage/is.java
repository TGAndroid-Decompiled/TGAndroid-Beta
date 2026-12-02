package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
public final class is extends c4 {
    public static final Parcelable.Creator<is> CREATOR = new srd((byte) 27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean n;
    public final Boolean r;

    public is(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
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
            if (obj instanceof is) {
                is isVar = (is) obj;
                if (qe1.d(this.a, isVar.a) && qe1.d(this.b, isVar.b) && qe1.d(this.c, isVar.c) && qe1.d(this.d, isVar.d) && qe1.d(this.e, isVar.e) && qe1.d(this.f, isVar.f) && qe1.d(this.h, isVar.h)) {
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
        StringBuilder l = utb.l("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        l.append(size);
        l.append(", senderAppIdentifier: ");
        l.append(this.d);
        l.append(", senderAppLaunchUrl: ");
        ny6.u(l, valueOf, ", iconUrl: ", this.f, ", type: ");
        l.append(this.h);
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        w4f.l(parcel, 6, this.d);
        w4f.k(parcel, 7, this.e, i);
        w4f.l(parcel, 8, this.f);
        w4f.l(parcel, 9, this.h);
        w4f.a(parcel, 10, this.n);
        w4f.a(parcel, 11, this.r);
        w4f.s(parcel, r);
    }
}
