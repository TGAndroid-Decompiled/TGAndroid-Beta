package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class tv5 {
    public static final Charset a;
    public static final byte[] b;

    static {
        Charset.forName("US-ASCII");
        a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new km2(bArr, 0, 0, false).e(0);
        } catch (fw5 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        b8d.i(str);
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
