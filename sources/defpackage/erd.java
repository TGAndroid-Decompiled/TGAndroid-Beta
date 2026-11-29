package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class erd {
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
                throw vsd.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (vsd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static vqd a(Object obj, Object obj2) {
        vqd vqdVar = (vqd) ((ihd) obj);
        tqd tqdVar = (tqd) vqdVar.a(5);
        tqdVar.a(vqdVar);
        ihd ihdVar = (ihd) obj2;
        if (tqdVar.a.getClass().isInstance(ihdVar)) {
            tqdVar.a((vqd) ihdVar);
            return tqdVar.c();
        }
        no5.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
