package defpackage;

import android.os.Bundle;
import android.util.Log;
public final class sd9 {
    public final td9 a;

    public sd9(td9 td9Var) {
        this.a = td9Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        td9 td9Var = this.a;
        td9Var.g = string;
        td9Var.h = bundle.getString("transferableTitle");
    }
}
