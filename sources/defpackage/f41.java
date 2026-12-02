package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
public final class f41 implements Parcelable {
    public static final Parcelable.Creator<f41> CREATOR = new e41((byte) 0);
    public final Bundle a;

    public f41(Object obj) {
        ArrayMap arrayMap = t41.a;
        String i = t41.i(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(i));
        }
        this.a = t41.o(obj, i, new r41(null, "", new ArrayDeque()));
    }

    public final Object a() {
        ArrayMap arrayMap = t41.a;
        boolean isLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.a;
        if (isLoggable) {
            String str = (String) t41.b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return t41.f(bundle, new r41(null, "", new ArrayDeque()));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public f41(Bundle bundle) {
        this.a = bundle;
    }
}
