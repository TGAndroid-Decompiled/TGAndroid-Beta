package defpackage;

import android.content.Context;
import java.io.File;
public final class qm4 implements dv4 {
    public final byte a;
    public final Context b;

    public qm4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = vqe.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                rm4.b(a);
                return a;
            default:
                File a2 = vqe.a(context, "firebaseSessions/sessionDataStore.data");
                rm4.b(a2);
                return a2;
        }
    }
}
