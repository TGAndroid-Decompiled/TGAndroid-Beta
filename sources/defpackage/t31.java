package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
public final class t31 implements Parcelable {
    public static final Parcelable.Creator<t31> CREATOR = new s31((byte) 0);
    public final Bundle a;

    public t31(Object obj) {
        ArrayMap arrayMap = h41.a;
        String i = h41.i(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(i));
        }
        this.a = h41.o(obj, i, new f41(null, "", new ArrayDeque()));
    }

    public final Object a() {
        ArrayMap arrayMap = h41.a;
        boolean isLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.a;
        if (isLoggable) {
            String str = (String) h41.b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return h41.f(bundle, new f41(null, "", new ArrayDeque()));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public t31(Bundle bundle) {
        this.a = bundle;
    }
}
