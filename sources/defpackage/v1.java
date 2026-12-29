package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v1 implements Parcelable.ClassLoaderCreator {
    public final byte a;

    public v1(byte b) {
        this.a = b;
    }

    @Override
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return w1.b;
                }
                rfe.b("superState must be null");
                return null;
            case 1:
                return new wh9(parcel, classLoader);
            case 2:
                return new u6a(parcel, classLoader);
            case 3:
                return new lve(parcel, classLoader);
            default:
                return new zif(parcel, classLoader);
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new wh9[i];
            case 2:
                return new u6a[i];
            case 3:
                return new lve[i];
            default:
                return new zif[i];
        }
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                rfe.b("superState must be null");
                return null;
            case 1:
                return new wh9(parcel, null);
            case 2:
                return new u6a(parcel, null);
            case 3:
                return new lve(parcel, null);
            default:
                return new zif(parcel, null);
        }
    }
}
