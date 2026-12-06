package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class i1f {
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
                throw h2f.a();
            }
            throw h2f.b();
        } catch (h2f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static p0f b(Object obj, Object obj2) {
        p0f p0fVar = (p0f) ((sqe) obj);
        l0f l0fVar = (l0f) p0fVar.d(5);
        l0fVar.a(p0fVar);
        sqe sqeVar = (sqe) obj2;
        if (l0fVar.a.getClass().isInstance(sqeVar)) {
            l0fVar.a((p0f) sqeVar);
            return l0fVar.e();
        }
        eg6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
