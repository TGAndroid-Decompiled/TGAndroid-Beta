package defpackage;

import android.content.Context;
import java.io.File;
public final class bo4 implements uw4 {
    public final byte a;
    public final Context b;

    public bo4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = lgh.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                co4.b(a);
                return a;
            default:
                File a2 = lgh.a(context, "firebaseSessions/sessionDataStore.data");
                co4.b(a2);
                return a2;
        }
    }
}
