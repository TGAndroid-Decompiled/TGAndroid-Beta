package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class u37 implements Parcelable {
    public static final Parcelable.Creator<u37> CREATOR = new r37((byte) 2);
    public final MediaSession.Token b;
    public ar5 c;
    public final Object a = new Object();
    public o9f d = null;

    public u37(MediaSession.Token token, k37 k37Var) {
        this.b = token;
        this.c = k37Var;
    }

    public final ar5 a() {
        ar5 ar5Var;
        synchronized (this.a) {
            ar5Var = this.c;
        }
        return ar5Var;
    }

    public final void b(ar5 ar5Var) {
        synchronized (this.a) {
            this.c = ar5Var;
        }
    }

    public final void c(o9f o9fVar) {
        synchronized (this.a) {
            this.d = o9fVar;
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
        if (!(obj instanceof u37)) {
            return false;
        }
        return this.b.equals(((u37) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
