package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum lz implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");
    
    public static final Parcelable.Creator<lz> CREATOR = new vgd((byte) 26);
    public final String a;

    lz(String str) {
        this.a = str;
    }

    public static lz a(String str) {
        lz[] values;
        for (lz lzVar : values()) {
            if (str.equals(lzVar.a)) {
                return lzVar;
            }
        }
        throw new Exception(jo4.x("Attachment ", str, " not supported"));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final String toString() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }
}
