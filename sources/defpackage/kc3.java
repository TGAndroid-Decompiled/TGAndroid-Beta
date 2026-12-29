package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.concurrent.Executors;
public final class kc3 {
    public final Context a;
    public final e43 b;
    public final k93 c;
    public final LogSessionId d;
    public kf4 e;
    public r94 f;

    public kc3(Context context, e43 e43Var, LogSessionId logSessionId) {
        BitmapFactory.Options options;
        this.a = context.getApplicationContext();
        this.b = e43Var;
        this.d = logSessionId;
        if (Build.VERSION.SDK_INT >= 26) {
            options = new BitmapFactory.Options();
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            options = null;
        }
        cmi cmiVar = new cmi(context);
        cmiVar.c = dwh.a(Executors.newSingleThreadExecutor());
        cmiVar.d = options;
        cmiVar.a = 4096;
        this.c = new k93(cmiVar);
    }
}
