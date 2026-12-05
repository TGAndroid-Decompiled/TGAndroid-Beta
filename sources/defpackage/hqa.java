package defpackage;

import android.content.Context;
import java.util.UUID;
public final class hqa {
    public static final wr2 b;
    public final Context a;

    static {
        vr2 b2 = wr2.b(hqa.class);
        b2.a(pg3.b(al7.class));
        b2.a(pg3.b(Context.class));
        b2.f = new ejd((byte) 4);
        b = b2.b();
    }

    public hqa(Context context) {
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
