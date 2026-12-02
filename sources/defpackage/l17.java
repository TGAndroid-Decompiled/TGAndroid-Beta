package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class l17 implements Parcelable {
    public static final Parcelable.Creator<l17> CREATOR = new j17((byte) 0);
    public final kw6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public l17(kw6 kw6Var, long j) {
        if (j != -1) {
            this.a = kw6Var;
            this.b = j;
            this.c = null;
            return;
        }
        of6.i("Id cannot be QueueItem.UNKNOWN_ID");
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

    public l17(Parcel parcel) {
        this.a = kw6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
