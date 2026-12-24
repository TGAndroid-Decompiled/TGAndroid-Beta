package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
public final class vs extends c4 {
    public static final Parcelable.Creator<vs> CREATOR = new nzd((byte) 27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean n;
    public final Boolean r;

    public vs(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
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
            if (obj instanceof vs) {
                vs vsVar = (vs) obj;
                if (af1.d(this.a, vsVar.a) && af1.d(this.b, vsVar.b) && af1.d(this.c, vsVar.c) && af1.d(this.d, vsVar.d) && af1.d(this.e, vsVar.e) && af1.d(this.f, vsVar.f) && af1.d(this.h, vsVar.h)) {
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
        StringBuilder l = m0c.l("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        l.append(size);
        l.append(", senderAppIdentifier: ");
        l.append(this.d);
        l.append(", senderAppLaunchUrl: ");
        j47.u(l, valueOf, ", iconUrl: ", this.f, ", type: ");
        l.append(this.h);
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        ucf.l(parcel, 6, this.d);
        ucf.k(parcel, 7, this.e, i);
        ucf.l(parcel, 8, this.f);
        ucf.l(parcel, 9, this.h);
        ucf.a(parcel, 10, this.n);
        ucf.a(parcel, 11, this.r);
        ucf.s(parcel, r);
    }
}
