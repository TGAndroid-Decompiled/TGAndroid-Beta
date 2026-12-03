package defpackage;

import android.content.Context;
public final class dk0 {
    public final Context a;

    public dk0(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context;
                return;
            default:
                this.a = context.getApplicationContext();
                return;
        }
    }
}
