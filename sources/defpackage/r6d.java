package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class r6d extends c4 {
    public static final Parcelable.Creator<r6d> CREATOR = new xed((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public r6d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r6d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof r6d)) {
            r6d r6dVar = (r6d) obj;
            if (m4f.a(this.b, r6dVar.b) && this.c == r6dVar.c && this.d == r6dVar.d) {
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
        StringBuilder o = lu2.o("Image ", this.c, "x", this.d, " ");
        o.append(uri);
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.k(parcel, 2, this.b, i);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        r7f.s(parcel, r);
    }

    public r6d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            jh6.j("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            jh6.j("width and height must not be negative");
            throw null;
        }
    }

    public r6d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
