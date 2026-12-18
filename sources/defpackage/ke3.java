package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.concurrent.Executors;
public final class ke3 {
    public final Context a;
    public final f63 b;
    public final kb3 c;
    public final LogSessionId d;
    public lu4 e;
    public gc4 f;

    public ke3(Context context, f63 f63Var, LogSessionId logSessionId) {
        BitmapFactory.Options options;
        this.a = context.getApplicationContext();
        this.b = f63Var;
        this.d = logSessionId;
        if (Build.VERSION.SDK_INT >= 26) {
            options = new BitmapFactory.Options();
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            options = null;
        }
        i6g i6gVar = new i6g(context);
        i6gVar.c = bgf.a(Executors.newSingleThreadExecutor());
        i6gVar.d = options;
        i6gVar.a = 4096;
        this.c = new kb3(i6gVar);
    }
}
