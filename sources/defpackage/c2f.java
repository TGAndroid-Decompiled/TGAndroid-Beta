package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class c2f {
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
                throw b3f.a();
            }
            throw b3f.b();
        } catch (b3f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static j1f b(Object obj, Object obj2) {
        j1f j1fVar = (j1f) ((lre) obj);
        f1f f1fVar = (f1f) j1fVar.d(5);
        f1fVar.a(j1fVar);
        lre lreVar = (lre) obj2;
        if (f1fVar.a.getClass().isInstance(lreVar)) {
            f1fVar.a((j1f) lreVar);
            return f1fVar.e();
        }
        jh6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
