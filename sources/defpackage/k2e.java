package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class k2e {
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
                throw b4e.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (b4e e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static b2e a(Object obj, Object obj2) {
        b2e b2eVar = (b2e) ((msd) obj);
        z1e z1eVar = (z1e) b2eVar.a(5);
        z1eVar.a(b2eVar);
        msd msdVar = (msd) obj2;
        if (z1eVar.a.getClass().isInstance(msdVar)) {
            z1eVar.a((b2e) msdVar);
            return z1eVar.c();
        }
        vi6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
