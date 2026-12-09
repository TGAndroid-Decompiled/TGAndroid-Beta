package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class fh9 {
    public final gh9 a;

    public fh9(gh9 gh9Var) {
        this.a = gh9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        gh9 gh9Var = this.a;
        gh9Var.g = string;
        gh9Var.h = bundle.getString("transferableTitle");
    }
}
