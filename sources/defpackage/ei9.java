package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class ei9 {
    public final fi9 a;

    public ei9(fi9 fi9Var) {
        this.a = fi9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        fi9 fi9Var = this.a;
        fi9Var.g = string;
        fi9Var.h = bundle.getString("transferableTitle");
    }
}
