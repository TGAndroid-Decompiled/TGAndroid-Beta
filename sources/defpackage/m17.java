package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class m17 implements Parcelable {
    public static final Parcelable.Creator<m17> CREATOR = new k17((byte) 0);
    public final lw6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public m17(lw6 lw6Var, long j) {
        if (j != -1) {
            this.a = lw6Var;
            this.b = j;
            this.c = null;
            return;
        }
        pf6.i("Id cannot be QueueItem.UNKNOWN_ID");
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
        return x07.p(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public m17(Parcel parcel) {
        this.a = lw6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
