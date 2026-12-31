package defpackage;

import android.content.Context;
import java.io.File;
public final class pl4 implements fu4 {
    public final byte a;
    public final Context b;

    public pl4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = jsh.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                ql4.b(a);
                return a;
            default:
                File a2 = jsh.a(context, "firebaseSessions/sessionDataStore.data");
                ql4.b(a2);
                return a2;
        }
    }
}
