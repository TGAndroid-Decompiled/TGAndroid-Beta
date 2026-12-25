package defpackage;

import android.content.Context;
import java.util.UUID;
public final class f1b {
    public static final wu2 b;
    public final Context a;

    static {
        vu2 b2 = wu2.b(f1b.class);
        b2.a(dl3.b(rt7.class));
        b2.a(dl3.b(Context.class));
        b2.f = new cnd((byte) 5);
        b = b2.b();
    }

    public f1b(Context context) {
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
