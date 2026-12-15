package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class bi9 {
    public final ci9 a;

    public bi9(ci9 ci9Var) {
        this.a = ci9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        ci9 ci9Var = this.a;
        ci9Var.g = string;
        ci9Var.h = bundle.getString("transferableTitle");
    }
}
