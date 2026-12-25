package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class nae {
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
                if ((0 - 0) + length <= Integer.MAX_VALUE) {
                    return;
                }
                throw ece.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (ece e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static eae a(Object obj, Object obj2) {
        eae eaeVar = (eae) ((r0e) obj);
        cae caeVar = (cae) eaeVar.a(5);
        caeVar.a(eaeVar);
        r0e r0eVar = (r0e) obj2;
        if (caeVar.a.getClass().isInstance(r0eVar)) {
            caeVar.a((eae) r0eVar);
            return caeVar.c();
        }
        to6.k("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
