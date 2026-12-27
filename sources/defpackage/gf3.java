package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.concurrent.Executors;
public final class gf3 {
    public final Context a;
    public final om0 b;
    public final gc3 c;
    public final LogSessionId d;
    public us4 e;
    public fd4 f;

    public gf3(Context context, om0 om0Var, LogSessionId logSessionId) {
        BitmapFactory.Options options;
        this.a = context.getApplicationContext();
        this.b = om0Var;
        this.d = logSessionId;
        if (Build.VERSION.SDK_INT >= 26) {
            options = new BitmapFactory.Options();
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            options = null;
        }
        bsh bshVar = new bsh(context);
        bshVar.c = v1h.a(Executors.newSingleThreadExecutor());
        bshVar.d = options;
        bshVar.a = 4096;
        this.c = new gc3(bshVar);
    }
}
