package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
public final class py7 extends View.BaseSavedState {
    public static final Parcelable.Creator<py7> CREATOR = new ha7((byte) 4);
    public int a;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return bxb.j(sb, this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
    }
}
