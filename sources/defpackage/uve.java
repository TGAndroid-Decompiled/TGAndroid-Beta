package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class uve {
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
                throw twe.a();
            }
            throw twe.b();
        } catch (twe e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static bve b(Object obj, Object obj2) {
        bve bveVar = (bve) ((ele) obj);
        xue xueVar = (xue) bveVar.d(5);
        xueVar.a(bveVar);
        ele eleVar = (ele) obj2;
        if (xueVar.a.getClass().isInstance(eleVar)) {
            xueVar.a((bve) eleVar);
            return xueVar.e();
        }
        kr5.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
