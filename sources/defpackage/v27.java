package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class v27 implements Parcelable {
    public static final Parcelable.Creator<v27> CREATOR = new s27((byte) 2);
    public final MediaSession.Token b;
    public zp5 c;
    public final Object a = new Object();
    public imc d = null;

    public v27(MediaSession.Token token, l27 l27Var) {
        this.b = token;
        this.c = l27Var;
    }

    public final zp5 a() {
        zp5 zp5Var;
        synchronized (this.a) {
            zp5Var = this.c;
        }
        return zp5Var;
    }

    public final void b(zp5 zp5Var) {
        synchronized (this.a) {
            this.c = zp5Var;
        }
    }

    public final void c(imc imcVar) {
        synchronized (this.a) {
            this.d = imcVar;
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
        if (!(obj instanceof v27)) {
            return false;
        }
        return this.b.equals(((v27) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
