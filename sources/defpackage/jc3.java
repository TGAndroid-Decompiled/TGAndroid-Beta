package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.concurrent.Executors;
public final class jc3 {
    public final Context a;
    public final d43 b;
    public final j93 c;
    public final LogSessionId d;
    public jf4 e;
    public q94 f;

    public jc3(Context context, d43 d43Var, LogSessionId logSessionId) {
        BitmapFactory.Options options;
        this.a = context.getApplicationContext();
        this.b = d43Var;
        this.d = logSessionId;
        if (Build.VERSION.SDK_INT >= 26) {
            options = new BitmapFactory.Options();
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            options = null;
        }
        iii iiiVar = new iii(context);
        iiiVar.c = msh.a(Executors.newSingleThreadExecutor());
        iiiVar.d = options;
        iiiVar.a = 4096;
        this.c = new j93(iiiVar);
    }
}
