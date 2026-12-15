package defpackage;

import android.content.Context;
import java.io.File;
public final class hn4 implements tv4 {
    public final byte a;
    public final Context b;

    public hn4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = cte.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                in4.b(a);
                return a;
            default:
                File a2 = cte.a(context, "firebaseSessions/sessionDataStore.data");
                in4.b(a2);
                return a2;
        }
    }
}
