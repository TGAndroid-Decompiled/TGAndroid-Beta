package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
public final class dz7 extends View.BaseSavedState {
    public static final Parcelable.Creator<dz7> CREATOR = new wa7((byte) 4);
    public int a;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return xyb.i(sb, this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
    }
}
