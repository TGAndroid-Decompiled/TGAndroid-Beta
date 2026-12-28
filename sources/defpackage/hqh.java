package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class hqh {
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
                throw hrh.a();
            }
            throw hrh.b();
        } catch (hrh e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static oph b(Object obj, Object obj2) {
        oph ophVar = (oph) ((rfh) obj);
        kph kphVar = (kph) ophVar.d(5);
        kphVar.a(ophVar);
        rfh rfhVar = (rfh) obj2;
        if (kphVar.a.getClass().isInstance(rfhVar)) {
            kphVar.a((oph) rfhVar);
            return kphVar.e();
        }
        ji6.l("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
