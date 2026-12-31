package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class c17 implements Parcelable {
    public static final Parcelable.Creator<c17> CREATOR = new a17((byte) 0);
    public final fw6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public c17(fw6 fw6Var, long j) {
        if (j != -1) {
            this.a = fw6Var;
            this.b = j;
            this.c = null;
            return;
        }
        qf6.j("Id cannot be QueueItem.UNKNOWN_ID");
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
        return zo6.r(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public c17(Parcel parcel) {
        this.a = fw6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
