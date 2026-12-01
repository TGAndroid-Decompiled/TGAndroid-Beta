package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class ltd {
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
                throw cvd.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (cvd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static ctd a(Object obj, Object obj2) {
        ctd ctdVar = (ctd) ((ojd) obj);
        atd atdVar = (atd) ctdVar.a(5);
        atdVar.a(ctdVar);
        ojd ojdVar = (ojd) obj2;
        if (atdVar.a.getClass().isInstance(ojdVar)) {
            atdVar.a((ctd) ojdVar);
            return atdVar.c();
        }
        te6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
