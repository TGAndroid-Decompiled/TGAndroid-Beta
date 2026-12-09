package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class h37 implements Parcelable {
    public static final Parcelable.Creator<h37> CREATOR = new e37((byte) 2);
    public final MediaSession.Token b;
    public aq5 c;
    public final Object a = new Object();
    public rmc d = null;

    public h37(MediaSession.Token token, x27 x27Var) {
        this.b = token;
        this.c = x27Var;
    }

    public final aq5 a() {
        aq5 aq5Var;
        synchronized (this.a) {
            aq5Var = this.c;
        }
        return aq5Var;
    }

    public final void b(aq5 aq5Var) {
        synchronized (this.a) {
            this.c = aq5Var;
        }
    }

    public final void c(rmc rmcVar) {
        synchronized (this.a) {
            this.d = rmcVar;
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
        if (!(obj instanceof h37)) {
            return false;
        }
        return this.b.equals(((h37) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
