package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class t1f {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length >= 0) {
                if (length <= Integer.MAX_VALUE) {
                    return;
                }
                throw s2f.a();
            }
            throw s2f.b();
        } catch (s2f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static a1f b(Object obj, Object obj2) {
        a1f a1fVar = (a1f) ((dre) obj);
        w0f w0fVar = (w0f) a1fVar.d(5);
        w0fVar.a(a1fVar);
        dre dreVar = (dre) obj2;
        if (w0fVar.a.getClass().isInstance(dreVar)) {
            w0fVar.a((a1f) dreVar);
            return w0fVar.e();
        }
        ih6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
