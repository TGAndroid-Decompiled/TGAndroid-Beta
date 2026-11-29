package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
public final class h41 implements Parcelable {
    public static final Parcelable.Creator<h41> CREATOR = new g41((byte) 0);
    public final Bundle a;

    public h41(Object obj) {
        ArrayMap arrayMap = v41.a;
        String i = v41.i(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(i));
        }
        this.a = v41.o(obj, i, new t41(null, "", new ArrayDeque()));
    }

    public final Object a() {
        ArrayMap arrayMap = v41.a;
        boolean isLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.a;
        if (isLoggable) {
            String str = (String) v41.b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return v41.f(bundle, new t41(null, "", new ArrayDeque()));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public h41(Bundle bundle) {
        this.a = bundle;
    }
}
