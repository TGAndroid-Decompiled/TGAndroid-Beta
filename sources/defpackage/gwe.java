package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class gwe {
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
                throw fxe.a();
            }
            throw fxe.b();
        } catch (fxe e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static nve b(Object obj, Object obj2) {
        nve nveVar = (nve) ((qle) obj);
        jve jveVar = (jve) nveVar.d(5);
        jveVar.a(nveVar);
        qle qleVar = (qle) obj2;
        if (jveVar.a.getClass().isInstance(qleVar)) {
            jveVar.a((nve) qleVar);
            return jveVar.e();
        }
        no5.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
