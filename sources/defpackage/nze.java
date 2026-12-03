package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class nze {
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
                throw m0f.a();
            }
            throw m0f.b();
        } catch (m0f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static uye b(Object obj, Object obj2) {
        uye uyeVar = (uye) ((xoe) obj);
        qye qyeVar = (qye) uyeVar.d(5);
        qyeVar.a(uyeVar);
        xoe xoeVar = (xoe) obj2;
        if (qyeVar.a.getClass().isInstance(xoeVar)) {
            qyeVar.a((uye) xoeVar);
            return qyeVar.e();
        }
        pf6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
