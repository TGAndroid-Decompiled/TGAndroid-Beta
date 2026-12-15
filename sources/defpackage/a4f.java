package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class a4f {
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
                throw z4f.a();
            }
            throw z4f.b();
        } catch (z4f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static h3f b(Object obj, Object obj2) {
        h3f h3fVar = (h3f) ((kte) obj);
        d3f d3fVar = (d3f) h3fVar.d(5);
        d3fVar.a(h3fVar);
        kte kteVar = (kte) obj2;
        if (d3fVar.a.getClass().isInstance(kteVar)) {
            d3fVar.a((h3f) kteVar);
            return d3fVar.e();
        }
        ji6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
