package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class sq9 {
    public final tq9 a;

    public sq9(tq9 tq9Var) {
        this.a = tq9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        tq9 tq9Var = this.a;
        tq9Var.g = string;
        tq9Var.h = bundle.getString("transferableTitle");
    }
}
