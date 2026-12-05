package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class r5d extends c4 {
    public static final Parcelable.Creator<r5d> CREATOR = new ydd((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public r5d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r5d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof r5d)) {
            r5d r5dVar = (r5d) obj;
            if (k3f.a(this.b, r5dVar.b) && this.c == r5dVar.c && this.d == r5dVar.d) {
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
        StringBuilder o = zt2.o("Image ", this.c, "x", this.d, " ");
        o.append(uri);
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.k(parcel, 2, this.b, i);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q6f.s(parcel, r);
    }

    public r5d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            zf6.i("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            zf6.i("width and height must not be negative");
            throw null;
        }
    }

    public r5d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
