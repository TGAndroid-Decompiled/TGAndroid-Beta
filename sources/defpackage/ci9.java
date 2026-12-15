package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class ci9 {
    public final di9 a;

    public ci9(di9 di9Var) {
        this.a = di9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        di9 di9Var = this.a;
        di9Var.g = string;
        di9Var.h = bundle.getString("transferableTitle");
    }
}
