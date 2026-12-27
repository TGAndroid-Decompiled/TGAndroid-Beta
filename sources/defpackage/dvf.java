package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class dvf {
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
                throw uwf.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (uwf e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static uuf a(Object obj, Object obj2) {
        uuf uufVar = (uuf) ((hlf) obj);
        suf sufVar = (suf) uufVar.a(5);
        sufVar.a(uufVar);
        hlf hlfVar = (hlf) obj2;
        if (sufVar.a.getClass().isInstance(hlfVar)) {
            sufVar.a((uuf) hlfVar);
            return sufVar.c();
        }
        po6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
