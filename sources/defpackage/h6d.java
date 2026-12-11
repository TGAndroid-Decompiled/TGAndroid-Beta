package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class h6d extends c4 {
    public static final Parcelable.Creator<h6d> CREATOR = new qed((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public h6d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof h6d)) {
            h6d h6dVar = (h6d) obj;
            if (d4f.a(this.b, h6dVar.b) && this.c == h6dVar.c && this.d == h6dVar.d) {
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
        StringBuilder o = ku2.o("Image ", this.c, "x", this.d, " ");
        o.append(uri);
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.k(parcel, 2, this.b, i);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        i7f.s(parcel, r);
    }

    public h6d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            ih6.i("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            ih6.i("width and height must not be negative");
            throw null;
        }
    }

    public h6d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
