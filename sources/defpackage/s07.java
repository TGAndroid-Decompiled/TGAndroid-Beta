package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class s07 implements Parcelable {
    public static final Parcelable.Creator<s07> CREATOR = new q07((byte) 0);
    public final rv6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public s07(rv6 rv6Var, long j) {
        if (j != -1) {
            this.a = rv6Var;
            this.b = j;
            this.c = null;
            return;
        }
        ue6.j("Id cannot be QueueItem.UNKNOWN_ID");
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
        return sw6.q(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public s07(Parcel parcel) {
        this.a = rv6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
