package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class a57 implements Parcelable {
    public static final Parcelable.Creator<a57> CREATOR = new y47((byte) 0);
    public final c07 a;
    public final long b;
    public MediaSession.QueueItem c;

    public a57(c07 c07Var, long j) {
        if (j != -1) {
            this.a = c07Var;
            this.b = j;
            this.c = null;
            return;
        }
        ej6.j("Id cannot be QueueItem.UNKNOWN_ID");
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
        return zt6.r(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public a57(Parcel parcel) {
        this.a = c07.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
