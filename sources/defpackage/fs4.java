package defpackage;

import android.content.Context;
import java.io.File;
public final class fs4 implements a15 {
    public final byte a;
    public final Context b;

    public fs4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = f6f.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                gs4.b(a);
                return a;
            default:
                File a2 = f6f.a(context, "firebaseSessions/sessionDataStore.data");
                gs4.b(a2);
                return a2;
        }
    }
}
