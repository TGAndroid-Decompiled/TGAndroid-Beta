package defpackage;

import android.content.Context;
import java.util.UUID;
public final class jra {
    public static final es2 b;
    public final Context a;

    static {
        ds2 b2 = es2.b(jra.class);
        b2.a(zg3.b(zl7.class));
        b2.a(zg3.b(Context.class));
        b2.f = new vjd((byte) 4);
        b = b2.b();
    }

    public jra(Context context) {
        this.a = context;
    }

    public final synchronized String a() {
        String string = this.a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        this.a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }
}
