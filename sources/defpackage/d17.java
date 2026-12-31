package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class d17 implements Parcelable {
    public static final Parcelable.Creator<d17> CREATOR = new a17((byte) 2);
    public final MediaSession.Token b;
    public wn5 c;
    public final Object a = new Object();
    public llf d = null;

    public d17(MediaSession.Token token, t07 t07Var) {
        this.b = token;
        this.c = t07Var;
    }

    public final wn5 a() {
        wn5 wn5Var;
        synchronized (this.a) {
            wn5Var = this.c;
        }
        return wn5Var;
    }

    public final void b(wn5 wn5Var) {
        synchronized (this.a) {
            this.c = wn5Var;
        }
    }

    public final void c(llf llfVar) {
        synchronized (this.a) {
            this.d = llfVar;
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
        if (!(obj instanceof d17)) {
            return false;
        }
        return this.b.equals(((d17) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
