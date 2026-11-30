package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class h0d extends c4 {
    public static final Parcelable.Creator<h0d> CREATOR = new p8d((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public h0d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h0d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof h0d)) {
            h0d h0dVar = (h0d) obj;
            if (txe.a(this.b, h0dVar.b) && this.c == h0dVar.c && this.d == h0dVar.d) {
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
        StringBuilder p = ks2.p("Image ", this.c, "x", this.d, " ");
        p.append(uri);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 2, this.b, i);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        a1f.s(parcel, r);
    }

    public h0d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            kr5.i("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            kr5.i("width and height must not be negative");
            throw null;
        }
    }

    public h0d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
