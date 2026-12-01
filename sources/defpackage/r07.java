package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class r07 implements Parcelable {
    public static final Parcelable.Creator<r07> CREATOR = new p07((byte) 0);
    public final qv6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public r07(qv6 qv6Var, long j) {
        if (j != -1) {
            this.a = qv6Var;
            this.b = j;
            this.c = null;
            return;
        }
        te6.i("Id cannot be QueueItem.UNKNOWN_ID");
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
        return rw6.q(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public r07(Parcel parcel) {
        this.a = qv6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
