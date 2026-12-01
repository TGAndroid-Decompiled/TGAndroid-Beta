package defpackage;

import android.content.Context;
import java.util.UUID;
public final class hoa {
    public static final ir2 b;
    public final Context a;

    static {
        hr2 b2 = ir2.b(hoa.class);
        b2.a(wf3.b(uj7.class));
        b2.a(wf3.b(Context.class));
        b2.f = new ngd((byte) 4);
        b = b2.b();
    }

    public hoa(Context context) {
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
