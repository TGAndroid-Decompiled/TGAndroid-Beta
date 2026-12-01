package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class qye {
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
                throw pze.a();
            }
            throw pze.b();
        } catch (pze e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static xxe b(Object obj, Object obj2) {
        xxe xxeVar = (xxe) ((zne) obj);
        txe txeVar = (txe) xxeVar.d(5);
        txeVar.a(xxeVar);
        zne zneVar = (zne) obj2;
        if (txeVar.a.getClass().isInstance(zneVar)) {
            txeVar.a((xxe) zneVar);
            return txeVar.e();
        }
        te6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
