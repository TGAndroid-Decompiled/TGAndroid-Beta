package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class c27 implements Parcelable {
    public static final Parcelable.Creator<c27> CREATOR = new a27((byte) 0);
    public final bx6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public c27(bx6 bx6Var, long j) {
        if (j != -1) {
            this.a = bx6Var;
            this.b = j;
            this.c = null;
            return;
        }
        eg6.i("Id cannot be QueueItem.UNKNOWN_ID");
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
        return ez6.p(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public c27(Parcel parcel) {
        this.a = bx6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
