package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class c4d extends c4 {
    public static final Parcelable.Creator<c4d> CREATOR = new kcd((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public c4d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c4d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof c4d)) {
            c4d c4dVar = (c4d) obj;
            if (q1f.a(this.b, c4dVar.b) && this.c == c4dVar.c && this.d == c4dVar.d) {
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
        StringBuilder p = wt2.p("Image ", this.c, "x", this.d, " ");
        p.append(uri);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.k(parcel, 2, this.b, i);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        w4f.s(parcel, r);
    }

    public c4d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            of6.i("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            of6.i("width and height must not be negative");
            throw null;
        }
    }

    public c4d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
