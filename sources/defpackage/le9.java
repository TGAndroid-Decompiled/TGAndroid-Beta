package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class le9 {
    public final me9 a;

    public le9(me9 me9Var) {
        this.a = me9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        me9 me9Var = this.a;
        me9Var.g = string;
        me9Var.h = bundle.getString("transferableTitle");
    }
}
