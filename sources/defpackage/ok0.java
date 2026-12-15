package defpackage;

import android.content.Context;
public final class ok0 {
    public final Context a;

    public ok0(Context context, byte b) {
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
