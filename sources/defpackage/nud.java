package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class nud {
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
                throw ewd.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (ewd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static eud a(Object obj, Object obj2) {
        eud eudVar = (eud) ((rkd) obj);
        cud cudVar = (cud) eudVar.a(5);
        cudVar.a(eudVar);
        rkd rkdVar = (rkd) obj2;
        if (cudVar.a.getClass().isInstance(rkdVar)) {
            cudVar.a((eud) rkdVar);
            return cudVar.c();
        }
        nf6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
