package defpackage;

import android.content.Context;
import java.io.File;
public final class am4 implements ju4 {
    public final byte a;
    public final Context b;

    public am4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = hoe.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                bm4.b(a);
                return a;
            default:
                File a2 = hoe.a(context, "firebaseSessions/sessionDataStore.data");
                bm4.b(a2);
                return a2;
        }
    }
}
