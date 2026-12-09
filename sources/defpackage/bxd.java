package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class bxd {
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
                throw syd.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (syd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static swd a(Object obj, Object obj2) {
        swd swdVar = (swd) ((fnd) obj);
        qwd qwdVar = (qwd) swdVar.a(5);
        qwdVar.a(swdVar);
        fnd fndVar = (fnd) obj2;
        if (qwdVar.a.getClass().isInstance(fndVar)) {
            qwdVar.a((swd) fndVar);
            return qwdVar.c();
        }
        jh6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
