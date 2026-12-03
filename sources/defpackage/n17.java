package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class n17 implements Parcelable {
    public static final Parcelable.Creator<n17> CREATOR = new k17((byte) 2);
    public final MediaSession.Token b;
    public jo5 c;
    public final Object a = new Object();
    public bkc d = null;

    public n17(MediaSession.Token token, d17 d17Var) {
        this.b = token;
        this.c = d17Var;
    }

    public final jo5 a() {
        jo5 jo5Var;
        synchronized (this.a) {
            jo5Var = this.c;
        }
        return jo5Var;
    }

    public final void b(jo5 jo5Var) {
        synchronized (this.a) {
            this.c = jo5Var;
        }
    }

    public final void c(bkc bkcVar) {
        synchronized (this.a) {
            this.d = bkcVar;
        }
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n17)) {
            return false;
        }
        return this.b.equals(((n17) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
