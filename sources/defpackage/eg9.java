package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eg9 extends w1 {
    public static final Parcelable.Creator<eg9> CREATOR = new v1((byte) 1);
    public Parcelable c;

    public eg9(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = parcel.readParcelable(classLoader == null ? vf9.class.getClassLoader() : classLoader);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.c, 0);
    }
}
