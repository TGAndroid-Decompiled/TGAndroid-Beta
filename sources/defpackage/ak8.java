package defpackage;

import android.graphics.Bitmap;
import java.util.HashMap;
public abstract class ak8 {
    public static vq3 a;
    public static final mw4 b = new mw4(25165824, (byte) 2);
    public static final iu4 c = new iu4(16, 0.75f, true, (byte) 2);
    public static final HashMap d = new HashMap();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
