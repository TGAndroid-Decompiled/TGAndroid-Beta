package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class oud {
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
                throw fwd.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (fwd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static fud a(Object obj, Object obj2) {
        fud fudVar = (fud) ((skd) obj);
        dud dudVar = (dud) fudVar.a(5);
        dudVar.a(fudVar);
        skd skdVar = (skd) obj2;
        if (dudVar.a.getClass().isInstance(skdVar)) {
            dudVar.a((fud) skdVar);
            return dudVar.c();
        }
        of6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
