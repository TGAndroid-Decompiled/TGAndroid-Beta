package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
public final class ss8 extends n56 implements qv4 {
    public final byte b;
    public final Context c;
    public final Object d;

    public ss8(byte b, Context context, Object obj) {
        super(0);
        this.b = b;
        this.c = context;
        this.d = obj;
    }

    @Override
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.d;
        Context context = this.c;
        switch (b) {
            case 0:
                return yse.a(context, ((String) ((y86) obj).a).concat(".preferences_pb"));
            default:
                SharedPreferences sharedPreferences = context.getSharedPreferences((String) obj, 0);
                sharedPreferences.getClass();
                return sharedPreferences;
        }
    }
}
