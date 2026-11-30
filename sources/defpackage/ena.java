package defpackage;

import android.content.Context;
import java.util.UUID;
public final class ena {
    public static final pq2 b;
    public final Context a;

    static {
        oq2 b2 = pq2.b(ena.class);
        b2.a(cf3.b(ui7.class));
        b2.a(cf3.b(Context.class));
        b2.f = new nfd((byte) 4);
        b = b2.b();
    }

    public ena(Context context) {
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
