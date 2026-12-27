package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class qa7 implements Parcelable {
    public static final Parcelable.Creator<qa7> CREATOR = new oa7((byte) 0);
    public final t57 a;
    public final long b;
    public MediaSession.QueueItem c;

    public qa7(t57 t57Var, long j) {
        if (j != -1) {
            this.a = t57Var;
            this.b = j;
            this.c = null;
            return;
        }
        po6.j("Id cannot be QueueItem.UNKNOWN_ID");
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
        return qz6.q(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public qa7(Parcel parcel) {
        this.a = t57.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
