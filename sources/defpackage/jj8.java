package defpackage;

import android.graphics.Bitmap;
import java.util.HashMap;
public abstract class jj8 {
    public static bq3 a;
    public static final uv4 b = new uv4(25165824, (byte) 2);
    public static final qt4 c = new qt4(16, 0.75f, true, (byte) 2);
    public static final HashMap d = new HashMap();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
