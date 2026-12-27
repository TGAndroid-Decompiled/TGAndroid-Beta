package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class mq9 {
    public final nq9 a;

    public mq9(nq9 nq9Var) {
        this.a = nq9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        nq9 nq9Var = this.a;
        nq9Var.g = string;
        nq9Var.h = bundle.getString("transferableTitle");
    }
}
