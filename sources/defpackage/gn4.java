package defpackage;

import android.content.Context;
import java.io.File;
public final class gn4 implements qv4 {
    public final byte a;
    public final Context b;

    public gn4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = yse.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                hn4.b(a);
                return a;
            default:
                File a2 = yse.a(context, "firebaseSessions/sessionDataStore.data");
                hn4.b(a2);
                return a2;
        }
    }
}
