package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class c8d extends c4 {
    public static final Parcelable.Creator<c8d> CREATOR = new igd((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public c8d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c8d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof c8d)) {
            c8d c8dVar = (c8d) obj;
            if (x5f.a(this.b, c8dVar.b) && this.c == c8dVar.c && this.d == c8dVar.d) {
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
        StringBuilder n = zu2.n("Image ", this.c, "x", this.d, " ");
        n.append(uri);
        return n.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.k(parcel, 2, this.b, i);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9f.s(parcel, r);
    }

    public c8d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            ei6.j("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            ei6.j("width and height must not be negative");
            throw null;
        }
    }

    public c8d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
