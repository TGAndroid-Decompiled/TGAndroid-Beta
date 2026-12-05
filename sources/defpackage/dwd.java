package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class dwd {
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
                throw uxd.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (uxd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static uvd a(Object obj, Object obj2) {
        uvd uvdVar = (uvd) ((hmd) obj);
        svd svdVar = (svd) uvdVar.a(5);
        svdVar.a(uvdVar);
        hmd hmdVar = (hmd) obj2;
        if (svdVar.a.getClass().isInstance(hmdVar)) {
            svdVar.a((uvd) hmdVar);
            return svdVar.c();
        }
        zf6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
