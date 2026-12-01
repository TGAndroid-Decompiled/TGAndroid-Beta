package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class vd9 {
    public final wd9 a;

    public vd9(wd9 wd9Var) {
        this.a = wd9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        wd9 wd9Var = this.a;
        wd9Var.g = string;
        wd9Var.h = bundle.getString("transferableTitle");
    }
}
