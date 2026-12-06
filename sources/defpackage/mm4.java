package defpackage;

import android.content.Context;
import java.io.File;
public final class mm4 implements yu4 {
    public final byte a;
    public final Context b;

    public mm4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = cqe.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                nm4.b(a);
                return a;
            default:
                File a2 = cqe.a(context, "firebaseSessions/sessionDataStore.data");
                nm4.b(a2);
                return a2;
        }
    }
}
