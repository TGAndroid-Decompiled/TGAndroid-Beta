package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ngf extends c4 {
    public static final Parcelable.Creator<ngf> CREATOR = new haf((byte) 11);
    public final float a;
    public final int b;

    public ngf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u3f.s(parcel, r);
    }
}
