package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class s4f extends c4 {
    public static final Parcelable.Creator<s4f> CREATOR = new bdf((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public s4f(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4f.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof s4f)) {
            s4f s4fVar = (s4f) obj;
            if (a3h.a(this.b, s4fVar.b) && this.c == s4fVar.c && this.d == s4fVar.d) {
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
        StringBuilder p = sw2.p("Image ", this.c, "x", this.d, " ");
        p.append(uri);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.k(parcel, 2, this.b, i);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        g6h.s(parcel, r);
    }

    public s4f(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            po6.j("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            po6.j("width and height must not be negative");
            throw null;
        }
    }

    public s4f(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
