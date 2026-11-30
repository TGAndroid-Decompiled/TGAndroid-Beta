package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class uz6 implements Parcelable {
    public static final Parcelable.Creator<uz6> CREATOR = new rz6((byte) 2);
    public final MediaSession.Token b;
    public qm5 c;
    public final Object a = new Object();
    public zhc d = null;

    public uz6(MediaSession.Token token, kz6 kz6Var) {
        this.b = token;
        this.c = kz6Var;
    }

    public final qm5 a() {
        qm5 qm5Var;
        synchronized (this.a) {
            qm5Var = this.c;
        }
        return qm5Var;
    }

    public final void b(qm5 qm5Var) {
        synchronized (this.a) {
            this.c = qm5Var;
        }
    }

    public final void c(zhc zhcVar) {
        synchronized (this.a) {
            this.d = zhcVar;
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
        if (!(obj instanceof uz6)) {
            return false;
        }
        return this.b.equals(((uz6) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
