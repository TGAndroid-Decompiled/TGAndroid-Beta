package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class vbe {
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
                throw nde.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (nde e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static mbe a(Object obj, Object obj2) {
        mbe mbeVar = (mbe) ((a2e) obj);
        kbe kbeVar = (kbe) mbeVar.a(5);
        kbeVar.a(mbeVar);
        a2e a2eVar = (a2e) obj2;
        if (kbeVar.a.getClass().isInstance(a2eVar)) {
            kbeVar.a((mbe) a2eVar);
            return kbeVar.c();
        }
        wo6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
