package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class d3d extends c4 {
    public static final Parcelable.Creator<d3d> CREATOR = new lbd((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public d3d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof d3d)) {
            d3d d3dVar = (d3d) obj;
            if (s0f.a(this.b, d3dVar.b) && this.c == d3dVar.c && this.d == d3dVar.d) {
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
        StringBuilder o = et2.o("Image ", this.c, "x", this.d, " ");
        o.append(uri);
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.k(parcel, 2, this.b, i);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        y3f.s(parcel, r);
    }

    public d3d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            te6.i("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            te6.i("width and height must not be negative");
            throw null;
        }
    }

    public d3d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
