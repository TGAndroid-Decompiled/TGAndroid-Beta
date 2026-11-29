package defpackage;

import android.content.Context;
import java.io.File;
public final class mk4 implements us4 {
    public final byte a;
    public final Context b;

    public mk4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = nke.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                nk4.b(a);
                return a;
            default:
                File a2 = nke.a(context, "firebaseSessions/sessionDataStore.data");
                nk4.b(a2);
                return a2;
        }
    }
}
