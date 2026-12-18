package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class e36 {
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
            new io2(bArr, 0, 0, false).e(0);
        } catch (r36 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ild.c(str);
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
