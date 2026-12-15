package defpackage;

import android.content.Context;
import java.io.File;
public final class en4 implements ov4 {
    public final byte a;
    public final Context b;

    public en4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = ose.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                fn4.b(a);
                return a;
            default:
                File a2 = ose.a(context, "firebaseSessions/sessionDataStore.data");
                fn4.b(a2);
                return a2;
        }
    }
}
