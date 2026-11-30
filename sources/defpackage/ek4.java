package defpackage;

import android.content.Context;
import java.io.File;
public final class ek4 implements ps4 {
    public final byte a;
    public final Context b;

    public ek4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = jje.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                fk4.b(a);
                return a;
            default:
                File a2 = jje.a(context, "firebaseSessions/sessionDataStore.data");
                fk4.b(a2);
                return a2;
        }
    }
}
