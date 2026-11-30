package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class ksd {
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
                throw bud.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (bud e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static bsd a(Object obj, Object obj2) {
        bsd bsdVar = (bsd) ((oid) obj);
        zrd zrdVar = (zrd) bsdVar.a(5);
        zrdVar.a(bsdVar);
        oid oidVar = (oid) obj2;
        if (zrdVar.a.getClass().isInstance(oidVar)) {
            zrdVar.a((bsd) oidVar);
            return zrdVar.c();
        }
        wd6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
