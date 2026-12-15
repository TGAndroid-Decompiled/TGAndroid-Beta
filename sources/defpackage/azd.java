package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class azd {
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
                throw r0e.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (r0e e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static ryd a(Object obj, Object obj2) {
        ryd rydVar = (ryd) ((epd) obj);
        pyd pydVar = (pyd) rydVar.a(5);
        pydVar.a(rydVar);
        epd epdVar = (epd) obj2;
        if (pydVar.a.getClass().isInstance(epdVar)) {
            pydVar.a((ryd) epdVar);
            return pydVar.c();
        }
        ji6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
