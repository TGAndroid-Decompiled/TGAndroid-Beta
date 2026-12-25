package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
public final class a09 extends ac6 implements y05 {
    public final byte b;
    public final Context c;
    public final Object d;

    public a09(byte b, Context context, Object obj) {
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
                return x4f.a(context, ((String) ((lf6) obj).a).concat(".preferences_pb"));
            default:
                SharedPreferences sharedPreferences = context.getSharedPreferences((String) obj, 0);
                sharedPreferences.getClass();
                return sharedPreferences;
        }
    }
}
