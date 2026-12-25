package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
public final class f61 implements Parcelable {
    public static final Parcelable.Creator<f61> CREATOR = new e61((byte) 0);
    public final Bundle a;

    public f61(Object obj) {
        ArrayMap arrayMap = t61.a;
        String i = t61.i(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(i));
        }
        this.a = t61.o(obj, i, new r61(null, "", new ArrayDeque()));
    }

    public final Object a() {
        ArrayMap arrayMap = t61.a;
        boolean isLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.a;
        if (isLoggable) {
            String str = (String) t61.b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return t61.f(bundle, new r61(null, "", new ArrayDeque()));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public f61(Bundle bundle) {
        this.a = bundle;
    }
}
