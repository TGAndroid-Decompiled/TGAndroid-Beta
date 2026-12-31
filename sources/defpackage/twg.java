package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class twg {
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
                throw jyg.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (jyg e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static kwg a(Object obj, Object obj2) {
        kwg kwgVar = (kwg) ((ymg) obj);
        iwg iwgVar = (iwg) kwgVar.a(5);
        iwgVar.a(kwgVar);
        ymg ymgVar = (ymg) obj2;
        if (iwgVar.a.getClass().isInstance(ymgVar)) {
            iwgVar.a((kwg) ymgVar);
            return iwgVar.c();
        }
        qf6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
