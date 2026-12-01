package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class t07 implements Parcelable {
    public static final Parcelable.Creator<t07> CREATOR = new q07((byte) 2);
    public final MediaSession.Token b;
    public on5 c;
    public final Object a = new Object();
    public ejc d = null;

    public t07(MediaSession.Token token, j07 j07Var) {
        this.b = token;
        this.c = j07Var;
    }

    public final on5 a() {
        on5 on5Var;
        synchronized (this.a) {
            on5Var = this.c;
        }
        return on5Var;
    }

    public final void b(on5 on5Var) {
        synchronized (this.a) {
            this.c = on5Var;
        }
    }

    public final void c(ejc ejcVar) {
        synchronized (this.a) {
            this.d = ejcVar;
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
        if (!(obj instanceof t07)) {
            return false;
        }
        return this.b.equals(((t07) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
