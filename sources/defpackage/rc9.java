package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class rc9 {
    public final sc9 a;

    public rc9(sc9 sc9Var) {
        this.a = sc9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        sc9 sc9Var = this.a;
        sc9Var.g = string;
        sc9Var.h = bundle.getString("transferableTitle");
    }
}
