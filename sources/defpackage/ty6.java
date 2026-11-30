package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class ty6 implements Parcelable {
    public static final Parcelable.Creator<ty6> CREATOR = new qy6((byte) 2);
    public final MediaSession.Token b;
    public ml5 c;
    public final Object a = new Object();
    public rgc d = null;

    public ty6(MediaSession.Token token, jy6 jy6Var) {
        this.b = token;
        this.c = jy6Var;
    }

    public final ml5 a() {
        ml5 ml5Var;
        synchronized (this.a) {
            ml5Var = this.c;
        }
        return ml5Var;
    }

    public final void b(ml5 ml5Var) {
        synchronized (this.a) {
            this.c = ml5Var;
        }
    }

    public final void c(rgc rgcVar) {
        synchronized (this.a) {
            this.d = rgcVar;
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
        if (!(obj instanceof ty6)) {
            return false;
        }
        return this.b.equals(((ty6) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
