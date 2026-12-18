package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class m97 implements Parcelable {
    public static final Parcelable.Creator<m97> CREATOR = new k97((byte) 0);
    public final o47 a;
    public final long b;
    public MediaSession.QueueItem c;

    public m97(o47 o47Var, long j) {
        if (j != -1) {
            this.a = o47Var;
            this.b = j;
            this.c = null;
            return;
        }
        nn6.k("Id cannot be QueueItem.UNKNOWN_ID");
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
        return ny6.p(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public m97(Parcel parcel) {
        this.a = o47.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
