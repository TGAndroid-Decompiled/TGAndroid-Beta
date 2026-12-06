package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
public final class l41 implements Parcelable {
    public static final Parcelable.Creator<l41> CREATOR = new k41((byte) 0);
    public final Bundle a;

    public l41(Object obj) {
        ArrayMap arrayMap = z41.a;
        String i = z41.i(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(i));
        }
        this.a = z41.o(obj, i, new x41(null, "", new ArrayDeque()));
    }

    public final Object a() {
        ArrayMap arrayMap = z41.a;
        boolean isLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.a;
        if (isLoggable) {
            String str = (String) z41.b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return z41.f(bundle, new x41(null, "", new ArrayDeque()));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public l41(Bundle bundle) {
        this.a = bundle;
    }
}
