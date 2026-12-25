package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class ckd extends c4 {
    public static final Parcelable.Creator<ckd> CREATOR = new msd((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public ckd(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ckd.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ckd)) {
            ckd ckdVar = (ckd) obj;
            if (lif.a(this.b, ckdVar.b) && this.c == ckdVar.c && this.d == ckdVar.d) {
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
        StringBuilder p = yw2.p("Image ", this.c, "x", this.d, " ");
        p.append(uri);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.k(parcel, 2, this.b, i);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        nlf.s(parcel, r);
    }

    public ckd(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            to6.k("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            to6.k("width and height must not be negative");
            throw null;
        }
    }

    public ckd(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
