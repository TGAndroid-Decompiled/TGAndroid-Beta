package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
public final class rr extends View.BaseSavedState {
    public static final Parcelable.Creator<rr> CREATOR = new m41((byte) 3);
    public boolean a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
    }
}
