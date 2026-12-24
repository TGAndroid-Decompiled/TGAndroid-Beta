package defpackage;

import android.content.Context;
import java.util.UUID;
public final class pua {
    public static final os2 b;
    public final Context a;

    static {
        ns2 b2 = os2.b(pua.class);
        b2.a(ih3.b(eo7.class));
        b2.a(ih3.b(Context.class));
        b2.f = new kpd((byte) 4);
        b = b2.b();
    }

    public pua(Context context) {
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
