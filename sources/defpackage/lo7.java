package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
public final class lo7 extends View.BaseSavedState {
    public static final Parcelable.Creator<lo7> CREATOR = new p07((byte) 4);
    public int a;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return nm9.k(sb, this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
    }
}
