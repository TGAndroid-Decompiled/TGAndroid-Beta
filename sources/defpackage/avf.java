package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class avf extends c4 {
    public static final Parcelable.Creator<avf> CREATOR = new l3g((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public avf(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.avf.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof avf)) {
            avf avfVar = (avf) obj;
            if (tth.a(this.b, avfVar.b) && this.c == avfVar.c && this.d == avfVar.d) {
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
        StringBuilder p = du2.p("Image ", this.c, "x", this.d, " ");
        p.append(uri);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.k(parcel, 2, this.b, i);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        wwh.s(parcel, r);
    }

    public avf(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            ji6.l("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            ji6.l("width and height must not be negative");
            throw null;
        }
    }

    public avf(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
