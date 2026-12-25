package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class sp9 {
    public final tp9 a;

    public sp9(tp9 tp9Var) {
        this.a = tp9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        tp9 tp9Var = this.a;
        tp9Var.g = string;
        tp9Var.h = bundle.getString("transferableTitle");
    }
}
