package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class c3d extends c4 {
    public static final Parcelable.Creator<c3d> CREATOR = new kbd((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public c3d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c3d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof c3d)) {
            c3d c3dVar = (c3d) obj;
            if (r0f.a(this.b, c3dVar.b) && this.c == c3dVar.c && this.d == c3dVar.d) {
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
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.k(parcel, 2, this.b, i);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        x3f.s(parcel, r);
    }

    public c3d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            ue6.j("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            ue6.j("width and height must not be negative");
            throw null;
        }
    }

    public c3d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
