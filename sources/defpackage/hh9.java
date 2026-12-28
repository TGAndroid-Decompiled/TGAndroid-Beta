package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class hh9 {
    public final ih9 a;

    public hh9(ih9 ih9Var) {
        this.a = ih9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        ih9 ih9Var = this.a;
        ih9Var.g = string;
        ih9Var.h = bundle.getString("transferableTitle");
    }
}
