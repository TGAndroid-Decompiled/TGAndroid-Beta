package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class mye {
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
                throw lze.a();
            }
            throw lze.b();
        } catch (lze e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static txe b(Object obj, Object obj2) {
        txe txeVar = (txe) ((vne) obj);
        pxe pxeVar = (pxe) txeVar.d(5);
        pxeVar.a(txeVar);
        vne vneVar = (vne) obj2;
        if (pxeVar.a.getClass().isInstance(vneVar)) {
            pxeVar.a((txe) vneVar);
            return pxeVar.e();
        }
        te6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
