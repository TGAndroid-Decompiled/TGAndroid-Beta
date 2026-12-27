package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
public final class b61 implements Parcelable {
    public static final Parcelable.Creator<b61> CREATOR = new a61((byte) 0);
    public final Bundle a;

    public b61(Object obj) {
        ArrayMap arrayMap = p61.a;
        String i = p61.i(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(i));
        }
        this.a = p61.o(obj, i, new n61(null, "", new ArrayDeque()));
    }

    public final Object a() {
        ArrayMap arrayMap = p61.a;
        boolean isLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.a;
        if (isLoggable) {
            String str = (String) p61.b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return p61.f(bundle, new n61(null, "", new ArrayDeque()));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public b61(Bundle bundle) {
        this.a = bundle;
    }
}
