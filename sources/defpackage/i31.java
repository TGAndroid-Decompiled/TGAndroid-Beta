package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
public final class i31 implements Parcelable {
    public static final Parcelable.Creator<i31> CREATOR = new h31((byte) 0);
    public final Bundle a;

    public i31(Object obj) {
        ArrayMap arrayMap = w31.a;
        String i = w31.i(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(i));
        }
        this.a = w31.o(obj, i, new u31(null, "", new ArrayDeque()));
    }

    public final Object a() {
        ArrayMap arrayMap = w31.a;
        boolean isLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.a;
        if (isLoggable) {
            String str = (String) w31.b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return w31.f(bundle, new u31(null, "", new ArrayDeque()));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public i31(Bundle bundle) {
        this.a = bundle;
    }
}
