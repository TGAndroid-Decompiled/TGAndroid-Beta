package defpackage;

import android.content.Context;
import java.util.UUID;
public final class ssa {
    public static final cs2 b;
    public final Context a;

    static {
        bs2 b2 = cs2.b(ssa.class);
        b2.a(ci3.b(do7.class));
        b2.a(ci3.b(Context.class));
        b2.f = new v1g((byte) 5);
        b = b2.b();
    }

    public ssa(Context context) {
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
