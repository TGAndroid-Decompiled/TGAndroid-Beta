package defpackage;

import android.content.Context;
import java.io.File;
public final class ds4 implements y05 {
    public final byte a;
    public final Context b;

    public ds4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = x4f.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                es4.b(a);
                return a;
            default:
                File a2 = x4f.a(context, "firebaseSessions/sessionDataStore.data");
                es4.b(a2);
                return a2;
        }
    }
}
