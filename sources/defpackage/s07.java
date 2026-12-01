package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class s07 implements Parcelable {
    public static final Parcelable.Creator<s07> CREATOR = new p07((byte) 2);
    public final MediaSession.Token b;
    public nn5 c;
    public final Object a = new Object();
    public bjc d = null;

    public s07(MediaSession.Token token, i07 i07Var) {
        this.b = token;
        this.c = i07Var;
    }

    public final nn5 a() {
        nn5 nn5Var;
        synchronized (this.a) {
            nn5Var = this.c;
        }
        return nn5Var;
    }

    public final void b(nn5 nn5Var) {
        synchronized (this.a) {
            this.c = nn5Var;
        }
    }

    public final void c(bjc bjcVar) {
        synchronized (this.a) {
            this.d = bjcVar;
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
        if (!(obj instanceof s07)) {
            return false;
        }
        return this.b.equals(((s07) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
