package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class p37 implements Parcelable {
    public static final Parcelable.Creator<p37> CREATOR = new n37((byte) 0);
    public final py6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public p37(py6 py6Var, long j) {
        if (j != -1) {
            this.a = py6Var;
            this.b = j;
            this.c = null;
            return;
        }
        ei6.j("Id cannot be QueueItem.UNKNOWN_ID");
        throw null;
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem { Description=");
        sb.append(this.a);
        sb.append(", Id=");
        return a37.p(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public p37(Parcel parcel) {
        this.a = py6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
