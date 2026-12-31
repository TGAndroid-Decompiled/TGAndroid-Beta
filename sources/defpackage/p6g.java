package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class p6g extends e4 {
    public static final Parcelable.Creator<p6g> CREATOR = new veg((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public p6g(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p6g.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof p6g)) {
            p6g p6gVar = (p6g) obj;
            if (t5i.a(this.b, p6gVar.b) && this.c == p6gVar.c && this.d == p6gVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        String uri = this.b.toString();
        StringBuilder p = os2.p("Image ", this.c, "x", this.d, " ");
        p.append(uri);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.k(parcel, 2, this.b, i);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o8i.s(parcel, r);
    }

    public p6g(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            qf6.j("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            qf6.j("width and height must not be negative");
            throw null;
        }
    }

    public p6g(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
