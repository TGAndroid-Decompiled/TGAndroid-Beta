package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
public final class q41 implements Parcelable {
    public static final Parcelable.Creator<q41> CREATOR = new p41((byte) 0);
    public final Bundle a;

    public q41(Object obj) {
        ArrayMap arrayMap = e51.a;
        String i = e51.i(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(i));
        }
        this.a = e51.o(obj, i, new c51(null, "", new ArrayDeque()));
    }

    public final Object a() {
        ArrayMap arrayMap = e51.a;
        boolean isLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.a;
        if (isLoggable) {
            String str = (String) e51.b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return e51.f(bundle, new c51(null, "", new ArrayDeque()));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public q41(Bundle bundle) {
        this.a = bundle;
    }
}
