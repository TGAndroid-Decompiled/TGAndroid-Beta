package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class bg9 {
    public final cg9 a;

    public bg9(cg9 cg9Var) {
        this.a = cg9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        cg9 cg9Var = this.a;
        cg9Var.g = string;
        cg9Var.h = bundle.getString("transferableTitle");
    }
}
