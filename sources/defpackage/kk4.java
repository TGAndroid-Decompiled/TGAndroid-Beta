package defpackage;

import android.content.Context;
import java.io.File;
public final class kk4 implements us4 {
    public final byte a;
    public final Context b;

    public kk4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = ame.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                lk4.b(a);
                return a;
            default:
                File a2 = ame.a(context, "firebaseSessions/sessionDataStore.data");
                lk4.b(a2);
                return a2;
        }
    }
}
