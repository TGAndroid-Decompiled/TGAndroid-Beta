package defpackage;

import android.graphics.Bitmap;
import java.util.HashMap;
public abstract class lj8 {
    public static aq3 a;
    public static final tv4 b = new tv4(25165824, (byte) 2);
    public static final pt4 c = new pt4(16, 0.75f, true, (byte) 2);
    public static final HashMap d = new HashMap();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
