package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class pd9 {
    public final qd9 a;

    public pd9(qd9 qd9Var) {
        this.a = qd9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        qd9 qd9Var = this.a;
        qd9Var.g = string;
        qd9Var.h = bundle.getString("transferableTitle");
    }
}
