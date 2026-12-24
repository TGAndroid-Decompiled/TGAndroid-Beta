package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
public final class n41 implements Parcelable {
    public static final Parcelable.Creator<n41> CREATOR = new m41((byte) 0);
    public final Bundle a;

    public n41(Object obj) {
        ArrayMap arrayMap = b51.a;
        String i = b51.i(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(i));
        }
        this.a = b51.o(obj, i, new z41(null, "", new ArrayDeque()));
    }

    public final Object a() {
        ArrayMap arrayMap = b51.a;
        boolean isLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.a;
        if (isLoggable) {
            String str = (String) b51.b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return b51.f(bundle, new z41(null, "", new ArrayDeque()));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public n41(Bundle bundle) {
        this.a = bundle;
    }
}
