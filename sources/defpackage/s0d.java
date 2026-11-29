package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class s0d extends c4 {
    public static final Parcelable.Creator<s0d> CREATOR = new b9d((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public s0d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s0d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof s0d)) {
            s0d s0dVar = (s0d) obj;
            if (fye.a(this.b, s0dVar.b) && this.c == s0dVar.c && this.d == s0dVar.d) {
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
        StringBuilder p = ht2.p("Image ", this.c, "x", this.d, " ");
        p.append(uri);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.k(parcel, 2, this.b, i);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m1f.s(parcel, r);
    }

    public s0d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            no5.i("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            no5.i("width and height must not be negative");
            throw null;
        }
    }

    public s0d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
