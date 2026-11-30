package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class tz6 implements Parcelable {
    public static final Parcelable.Creator<tz6> CREATOR = new rz6((byte) 0);
    public final tu6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public tz6(tu6 tu6Var, long j) {
        if (j != -1) {
            this.a = tu6Var;
            this.b = j;
            this.c = null;
            return;
        }
        wd6.i("Id cannot be QueueItem.UNKNOWN_ID");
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
        return uv6.q(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public tz6(Parcel parcel) {
        this.a = tu6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
