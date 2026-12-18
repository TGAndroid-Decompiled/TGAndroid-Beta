package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class g9e {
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
                throw xae.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (xae e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static x8e a(Object obj, Object obj2) {
        x8e x8eVar = (x8e) ((mzd) obj);
        v8e v8eVar = (v8e) x8eVar.a(5);
        v8eVar.a(x8eVar);
        mzd mzdVar = (mzd) obj2;
        if (v8eVar.a.getClass().isInstance(mzdVar)) {
            v8eVar.a((x8e) mzdVar);
            return v8eVar.c();
        }
        nn6.k("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
