package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class ugf {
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
                throw thf.a();
            }
            throw thf.b();
        } catch (thf e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static bgf b(Object obj, Object obj2) {
        bgf bgfVar = (bgf) ((e6f) obj);
        xff xffVar = (xff) bgfVar.d(5);
        xffVar.a(bgfVar);
        e6f e6fVar = (e6f) obj2;
        if (xffVar.a.getClass().isInstance(e6fVar)) {
            xffVar.a((bgf) e6fVar);
            return xffVar.e();
        }
        wo6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
