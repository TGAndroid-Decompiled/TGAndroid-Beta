package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class ub9 {
    public final vb9 a;

    public ub9(vb9 vb9Var) {
        this.a = vb9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        vb9 vb9Var = this.a;
        vb9Var.g = string;
        vb9Var.h = bundle.getString("transferableTitle");
    }
}
