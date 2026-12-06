package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class iwd {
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
                throw zxd.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (zxd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static zvd a(Object obj, Object obj2) {
        zvd zvdVar = (zvd) ((mmd) obj);
        xvd xvdVar = (xvd) zvdVar.a(5);
        xvdVar.a(zvdVar);
        mmd mmdVar = (mmd) obj2;
        if (xvdVar.a.getClass().isInstance(mmdVar)) {
            xvdVar.a((zvd) mmdVar);
            return xvdVar.c();
        }
        eg6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
