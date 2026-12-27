package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class ra7 implements Parcelable {
    public static final Parcelable.Creator<ra7> CREATOR = new oa7((byte) 2);
    public final MediaSession.Token b;
    public pw5 c;
    public final Object a = new Object();
    public eje d = null;

    public ra7(MediaSession.Token token, ha7 ha7Var) {
        this.b = token;
        this.c = ha7Var;
    }

    public final pw5 a() {
        pw5 pw5Var;
        synchronized (this.a) {
            pw5Var = this.c;
        }
        return pw5Var;
    }

    public final void b(pw5 pw5Var) {
        synchronized (this.a) {
            this.c = pw5Var;
        }
    }

    public final void c(eje ejeVar) {
        synchronized (this.a) {
            this.d = ejeVar;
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
        if (!(obj instanceof ra7)) {
            return false;
        }
        return this.b.equals(((ra7) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
