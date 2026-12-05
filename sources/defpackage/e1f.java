package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class e1f {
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
                throw d2f.a();
            }
            throw d2f.b();
        } catch (d2f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static l0f b(Object obj, Object obj2) {
        l0f l0fVar = (l0f) ((nqe) obj);
        h0f h0fVar = (h0f) l0fVar.d(5);
        h0fVar.a(l0fVar);
        nqe nqeVar = (nqe) obj2;
        if (h0fVar.a.getClass().isInstance(nqeVar)) {
            h0fVar.a((l0f) nqeVar);
            return h0fVar.e();
        }
        zf6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
