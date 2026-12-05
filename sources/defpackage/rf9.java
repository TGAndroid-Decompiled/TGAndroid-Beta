package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class rf9 {
    public final sf9 a;

    public rf9(sf9 sf9Var) {
        this.a = sf9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        sf9 sf9Var = this.a;
        sf9Var.g = string;
        sf9Var.h = bundle.getString("transferableTitle");
    }
}
