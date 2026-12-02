package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class m17 implements Parcelable {
    public static final Parcelable.Creator<m17> CREATOR = new j17((byte) 2);
    public final MediaSession.Token b;
    public io5 c;
    public final Object a = new Object();
    public bkc d = null;

    public m17(MediaSession.Token token, c17 c17Var) {
        this.b = token;
        this.c = c17Var;
    }

    public final io5 a() {
        io5 io5Var;
        synchronized (this.a) {
            io5Var = this.c;
        }
        return io5Var;
    }

    public final void b(io5 io5Var) {
        synchronized (this.a) {
            this.c = io5Var;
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
        if (!(obj instanceof m17)) {
            return false;
        }
        return this.b.equals(((m17) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
