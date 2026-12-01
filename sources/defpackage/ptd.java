package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class ptd {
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
                throw gvd.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (gvd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static gtd a(Object obj, Object obj2) {
        gtd gtdVar = (gtd) ((sjd) obj);
        etd etdVar = (etd) gtdVar.a(5);
        etdVar.a(gtdVar);
        sjd sjdVar = (sjd) obj2;
        if (etdVar.a.getClass().isInstance(sjdVar)) {
            etdVar.a((gtd) sjdVar);
            return etdVar.c();
        }
        te6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
