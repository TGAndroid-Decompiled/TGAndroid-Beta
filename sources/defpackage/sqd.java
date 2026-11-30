package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class sqd {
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
                throw jsd.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (jsd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static jqd a(Object obj, Object obj2) {
        jqd jqdVar = (jqd) ((wgd) obj);
        hqd hqdVar = (hqd) jqdVar.a(5);
        hqdVar.a(jqdVar);
        wgd wgdVar = (wgd) obj2;
        if (hqdVar.a.getClass().isInstance(wgdVar)) {
            hqdVar.a((jqd) wgdVar);
            return hqdVar.c();
        }
        kr5.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
