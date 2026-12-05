package defpackage;

import android.content.Context;
import java.io.File;
public final class km4 implements tu4 {
    public final byte a;
    public final Context b;

    public km4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = xpe.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                lm4.b(a);
                return a;
            default:
                File a2 = xpe.a(context, "firebaseSessions/sessionDataStore.data");
                lm4.b(a2);
                return a2;
        }
    }
}
