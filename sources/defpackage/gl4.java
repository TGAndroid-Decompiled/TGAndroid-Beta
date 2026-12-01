package defpackage;

import android.content.Context;
import java.io.File;
public final class gl4 implements qt4 {
    public final byte a;
    public final Context b;

    public gl4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = fne.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                hl4.b(a);
                return a;
            default:
                File a2 = fne.a(context, "firebaseSessions/sessionDataStore.data");
                hl4.b(a2);
                return a2;
        }
    }
}
