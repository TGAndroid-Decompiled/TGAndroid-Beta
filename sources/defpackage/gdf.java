package defpackage;

import android.content.SharedPreferences;
public abstract class gdf {
    public static void a() {
        SharedPreferences.Editor edit = pq7.f1().edit();
        for (ys5 ys5Var : ys5.values()) {
            edit.remove(ys5Var.a);
        }
        edit.apply();
    }
}
