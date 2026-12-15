package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class m3f {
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
                throw l4f.a();
            }
            throw l4f.b();
        } catch (l4f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static t2f b(Object obj, Object obj2) {
        t2f t2fVar = (t2f) ((wse) obj);
        p2f p2fVar = (p2f) t2fVar.d(5);
        p2fVar.a(t2fVar);
        wse wseVar = (wse) obj2;
        if (p2fVar.a.getClass().isInstance(wseVar)) {
            p2fVar.a((t2f) wseVar);
            return p2fVar.e();
        }
        ei6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
