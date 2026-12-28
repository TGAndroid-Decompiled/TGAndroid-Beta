package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class t37 implements Parcelable {
    public static final Parcelable.Creator<t37> CREATOR = new r37((byte) 0);
    public final vy6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public t37(vy6 vy6Var, long j) {
        if (j != -1) {
            this.a = vy6Var;
            this.b = j;
            this.c = null;
            return;
        }
        ji6.l("Id cannot be QueueItem.UNKNOWN_ID");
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
        return ss6.r(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public t37(Parcel parcel) {
        this.a = vy6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
