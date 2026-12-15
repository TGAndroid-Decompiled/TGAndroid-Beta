package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class t37 implements Parcelable {
    public static final Parcelable.Creator<t37> CREATOR = new q37((byte) 2);
    public final MediaSession.Token b;
    public wq5 c;
    public final Object a = new Object();
    public ioc d = null;

    public t37(MediaSession.Token token, j37 j37Var) {
        this.b = token;
        this.c = j37Var;
    }

    public final wq5 a() {
        wq5 wq5Var;
        synchronized (this.a) {
            wq5Var = this.c;
        }
        return wq5Var;
    }

    public final void b(wq5 wq5Var) {
        synchronized (this.a) {
            this.c = wq5Var;
        }
    }

    public final void c(ioc iocVar) {
        synchronized (this.a) {
            this.d = iocVar;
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
        if (!(obj instanceof t37)) {
            return false;
        }
        return this.b.equals(((t37) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
