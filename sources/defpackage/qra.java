package defpackage;

import android.content.Context;
import java.util.UUID;
public final class qra {
    public static final fs2 b;
    public final Context a;

    static {
        es2 b2 = fs2.b(qra.class);
        b2.a(ah3.b(mm7.class));
        b2.a(ah3.b(Context.class));
        b2.f = new dkd((byte) 4);
        b = b2.b();
    }

    public qra(Context context) {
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
