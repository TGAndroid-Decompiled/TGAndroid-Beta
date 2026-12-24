package defpackage;

import android.content.Context;
import java.io.File;
public final class bn4 implements yv4 {
    public final byte a;
    public final Context b;

    public bn4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = wve.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                cn4.b(a);
                return a;
            default:
                File a2 = wve.a(context, "firebaseSessions/sessionDataStore.data");
                cn4.b(a2);
                return a2;
        }
    }
}
