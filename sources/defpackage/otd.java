package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class otd {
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
                throw fvd.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (fvd e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static ftd a(Object obj, Object obj2) {
        ftd ftdVar = (ftd) ((rjd) obj);
        dtd dtdVar = (dtd) ftdVar.a(5);
        dtdVar.a(ftdVar);
        rjd rjdVar = (rjd) obj2;
        if (dtdVar.a.getClass().isInstance(rjdVar)) {
            dtdVar.a((ftd) rjdVar);
            return dtdVar.c();
        }
        ue6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
