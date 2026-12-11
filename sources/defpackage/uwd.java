package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class uwd {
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
                throw lyd.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (lyd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static lwd a(Object obj, Object obj2) {
        lwd lwdVar = (lwd) ((ymd) obj);
        jwd jwdVar = (jwd) lwdVar.a(5);
        jwdVar.a(lwdVar);
        ymd ymdVar = (ymd) obj2;
        if (jwdVar.a.getClass().isInstance(ymdVar)) {
            jwdVar.a((lwd) ymdVar);
            return jwdVar.c();
        }
        ih6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
