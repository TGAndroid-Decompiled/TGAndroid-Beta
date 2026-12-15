package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class q37 implements Parcelable {
    public static final Parcelable.Creator<q37> CREATOR = new n37((byte) 2);
    public final MediaSession.Token b;
    public uq5 c;
    public final Object a = new Object();
    public boc d = null;

    public q37(MediaSession.Token token, g37 g37Var) {
        this.b = token;
        this.c = g37Var;
    }

    public final uq5 a() {
        uq5 uq5Var;
        synchronized (this.a) {
            uq5Var = this.c;
        }
        return uq5Var;
    }

    public final void b(uq5 uq5Var) {
        synchronized (this.a) {
            this.c = uq5Var;
        }
    }

    public final void c(boc bocVar) {
        synchronized (this.a) {
            this.d = bocVar;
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
        if (!(obj instanceof q37)) {
            return false;
        }
        return this.b.equals(((q37) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
