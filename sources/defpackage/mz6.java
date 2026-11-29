package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class mz6 implements Parcelable {
    public static final Parcelable.Creator<mz6> CREATOR = new jz6((byte) 2);
    public final MediaSession.Token b;
    public hm5 c;
    public final Object a = new Object();
    public chc d = null;

    public mz6(MediaSession.Token token, cz6 cz6Var) {
        this.b = token;
        this.c = cz6Var;
    }

    public final hm5 a() {
        hm5 hm5Var;
        synchronized (this.a) {
            hm5Var = this.c;
        }
        return hm5Var;
    }

    public final void b(hm5 hm5Var) {
        synchronized (this.a) {
            this.c = hm5Var;
        }
    }

    public final void c(chc chcVar) {
        synchronized (this.a) {
            this.d = chcVar;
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
        if (!(obj instanceof mz6)) {
            return false;
        }
        return this.b.equals(((mz6) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
