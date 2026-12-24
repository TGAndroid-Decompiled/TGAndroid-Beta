package defpackage;

import android.content.Context;
import java.util.UUID;
public final class f2b {
    public static final yu2 b;
    public final Context a;

    static {
        xu2 b2 = yu2.b(f2b.class);
        b2.a(fl3.b(fu7.class));
        b2.a(fl3.b(Context.class));
        b2.f = new kod((byte) 5);
        b = b2.b();
    }

    public f2b(Context context) {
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
