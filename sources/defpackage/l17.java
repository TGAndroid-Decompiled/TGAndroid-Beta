package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class l17 implements Parcelable {
    public static final Parcelable.Creator<l17> CREATOR = new i17((byte) 2);
    public final MediaSession.Token b;
    public ho5 c;
    public final Object a = new Object();
    public akc d = null;

    public l17(MediaSession.Token token, b17 b17Var) {
        this.b = token;
        this.c = b17Var;
    }

    public final ho5 a() {
        ho5 ho5Var;
        synchronized (this.a) {
            ho5Var = this.c;
        }
        return ho5Var;
    }

    public final void b(ho5 ho5Var) {
        synchronized (this.a) {
            this.c = ho5Var;
        }
    }

    public final void c(akc akcVar) {
        synchronized (this.a) {
            this.d = akcVar;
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
        if (!(obj instanceof l17)) {
            return false;
        }
        return this.b.equals(((l17) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
