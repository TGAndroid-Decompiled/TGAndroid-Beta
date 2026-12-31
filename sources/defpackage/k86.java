package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k86 implements Parcelable {
    public static final Parcelable.Creator<k86> CREATOR = new m41((byte) 24);
    public int a;
    public int b;
    public boolean c;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c ? 1 : 0);
    }
}
