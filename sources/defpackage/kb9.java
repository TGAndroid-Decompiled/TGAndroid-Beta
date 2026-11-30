package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class kb9 {
    public final lb9 a;

    public kb9(lb9 lb9Var) {
        this.a = lb9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        lb9 lb9Var = this.a;
        lb9Var.g = string;
        lb9Var.h = bundle.getString("transferableTitle");
    }
}
