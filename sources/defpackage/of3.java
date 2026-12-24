package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.concurrent.Executors;
public final class of3 {
    public final Context a;
    public final j73 b;
    public final oc3 c;
    public final LogSessionId d;
    public ct4 e;
    public md4 f;

    public of3(Context context, j73 j73Var, LogSessionId logSessionId) {
        BitmapFactory.Options options;
        this.a = context.getApplicationContext();
        this.b = j73Var;
        this.d = logSessionId;
        if (Build.VERSION.SDK_INT >= 26) {
            options = new BitmapFactory.Options();
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            options = null;
        }
        u8g u8gVar = new u8g(context);
        u8gVar.c = oif.a(Executors.newSingleThreadExecutor());
        u8gVar.d = options;
        u8gVar.a = 4096;
        this.c = new oc3(u8gVar);
    }
}
