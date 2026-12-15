package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class o8d extends c4 {
    public static final Parcelable.Creator<o8d> CREATOR = new tgd((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public o8d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o8d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof o8d)) {
            o8d o8dVar = (o8d) obj;
            if (j6f.a(this.b, o8dVar.b) && this.c == o8dVar.c && this.d == o8dVar.d) {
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
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.k(parcel, 2, this.b, i);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o9f.s(parcel, r);
    }

    public o8d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            hi6.j("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            hi6.j("width and height must not be negative");
            throw null;
        }
    }

    public o8d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
