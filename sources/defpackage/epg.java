package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class epg {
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
                throw vqg.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (vqg e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static vog a(Object obj, Object obj2) {
        vog vogVar = (vog) ((jfg) obj);
        tog togVar = (tog) vogVar.a(5);
        togVar.a(vogVar);
        jfg jfgVar = (jfg) obj2;
        if (togVar.a.getClass().isInstance(jfgVar)) {
            togVar.a((vog) jfgVar);
            return togVar.c();
        }
        ej6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
