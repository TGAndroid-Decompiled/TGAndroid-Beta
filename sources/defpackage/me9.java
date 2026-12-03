package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class me9 {
    public final ne9 a;

    public me9(ne9 ne9Var) {
        this.a = ne9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        ne9 ne9Var = this.a;
        ne9Var.g = string;
        ne9Var.h = bundle.getString("transferableTitle");
    }
}
