package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class j7f {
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
                throw i8f.a();
            }
            throw i8f.b();
        } catch (i8f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static q6f b(Object obj, Object obj2) {
        q6f q6fVar = (q6f) ((swe) obj);
        m6f m6fVar = (m6f) q6fVar.d(5);
        m6fVar.a(q6fVar);
        swe sweVar = (swe) obj2;
        if (m6fVar.a.getClass().isInstance(sweVar)) {
            m6fVar.a((q6f) sweVar);
            return m6fVar.e();
        }
        vi6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
